package com.kidsmarathi.domain.repository

import com.kidsmarathi.domain.model.Achievement
import com.kidsmarathi.domain.model.ChallengeRecord
import com.kidsmarathi.domain.model.ChallengeType
import com.kidsmarathi.domain.model.KidsMarathiGame
import com.kidsmarathi.domain.model.KidsMarathiLevel
import com.kidsmarathi.domain.model.Difficulty
import com.kidsmarathi.domain.model.EconomyState
import com.kidsmarathi.domain.model.PuzzleProfile
import com.kidsmarathi.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): KidsMarathiGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsMarathiGame
    suspend fun createTutorialGame(tutorialIndex: Int): KidsMarathiGame?
    suspend fun createEndlessGame(wave: Int): KidsMarathiGame
    suspend fun saveGame(game: KidsMarathiGame): Long
    suspend fun getGame(gameId: Long): KidsMarathiGame?
    suspend fun getInProgressGame(): KidsMarathiGame?
    fun observeInProgressGame(): Flow<KidsMarathiGame?>
    suspend fun completeGame(game: KidsMarathiGame): KidsMarathiGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsMarathiLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): KidsMarathiGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: KidsMarathiGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: KidsMarathiGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.kidsmarathi.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.kidsmarathi.domain.model.UserPreferences) -> com.kidsmarathi.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
