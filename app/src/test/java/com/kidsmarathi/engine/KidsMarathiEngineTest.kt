package com.kidsmarathi.engine

import com.kidsmarathi.domain.model.Difficulty
import org.junit.Assert.*
import org.junit.Test

class KidsMarathiEngineTest {

    @Test fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(KidsMarathiEngine.validateLevel(level))
    }

    @Test fun nextStep_advancesFromLearnToTrace() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsMarathiEngine.createInitialGame(level)
        assertEquals(0, game.currentStepIndex)
        game = KidsMarathiEngine.nextStep(game)
        assertEquals(1, game.currentStepIndex)
    }

    @Test fun completeTrace_allowsNextStep() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsMarathiEngine.createInitialGame(level)
        game = KidsMarathiEngine.nextStep(game)
        game = KidsMarathiEngine.completeTrace(game)
        assertTrue(game.traceCompleted)
        assertTrue(KidsMarathiEngine.canNextStep(game))
    }

    @Test fun selectQuizAnswer_correctCompletesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsMarathiEngine.createInitialGame(level)
        game = KidsMarathiEngine.nextStep(game)
        game = KidsMarathiEngine.completeTrace(game)
        game = KidsMarathiEngine.nextStep(game)
        game = KidsMarathiEngine.selectQuizAnswer(game, level.quizCorrectIndex)
        assertTrue(game.isCompleted)
        assertEquals(1, game.score)
    }

    @Test fun addTracePoint_autoCompletesWhenEnoughPointsNearOutline() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsMarathiEngine.createInitialGame(level)
        game = KidsMarathiEngine.nextStep(game)
        repeat(KidsMarathiEngine.TRACE_MIN_POINTS) { game = KidsMarathiEngine.addTracePoint(game, 0.5f, 0.5f) }
        assertTrue(game.traceCompleted)
    }

    @Test fun generatedLevel_isValid() {
        val level = KidsMarathiGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(KidsMarathiEngine.validateLevel(level))
    }

    @Test fun generator_sameSeed_producesSameQuizOptions() {
        val a = KidsMarathiGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = KidsMarathiGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.quizOptions, b.quizOptions)
        assertEquals(a.letterIndex, b.letterIndex)
    }

    @Test fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsMarathiEngine.createInitialGame(level)
        game = KidsMarathiEngine.nextStep(game)
        game = KidsMarathiEngine.completeTrace(game)
        game = KidsMarathiEngine.nextStep(game)
        assertTrue(KidsMarathiEngine.canApplyHint(game))
        val hinted = KidsMarathiEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.quizCorrectIndex))
    }
}
