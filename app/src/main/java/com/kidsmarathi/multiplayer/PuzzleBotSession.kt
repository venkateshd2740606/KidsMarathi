package com.kidsmarathi.multiplayer

import com.kidsmarathi.domain.model.KidsMarathiGame
import com.kidsmarathi.domain.model.Difficulty
import com.kidsmarathi.domain.model.LearningStepMode
import com.kidsmarathi.domain.model.MultiplayerMode
import com.kidsmarathi.domain.model.MultiplayerSession
import com.kidsmarathi.engine.KidsMarathiEngine
import com.kidsmarathi.engine.KidsMarathiGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: KidsMarathiGame? = null
    private var botGame: KidsMarathiGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = KidsMarathiGenerator.generate(seed, 1, difficulty)
        val game = KidsMarathiEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): KidsMarathiGame? = playerGame

    fun applyPlayerAction(game: KidsMarathiGame, action: (KidsMarathiGame) -> KidsMarathiGame): KidsMarathiGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): KidsMarathiGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            LearningStepMode.LEARN -> KidsMarathiEngine.nextStep(game)
            LearningStepMode.TRACE -> {
                var traced = game
                repeat(8) {
                    traced = KidsMarathiEngine.addTracePoint(traced, 0.5f, 0.5f)
                }
                KidsMarathiEngine.completeTrace(traced)
            }
            LearningStepMode.QUIZ -> {
                val answer = KidsMarathiEngine.botQuizAnswer(game) ?: return game
                KidsMarathiEngine.selectQuizAnswer(game, answer)
            }
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = KidsMarathiGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = KidsMarathiEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
