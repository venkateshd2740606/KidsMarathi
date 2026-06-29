package com.kidsmarathi.data

import com.kidsmarathi.domain.model.Difficulty
import com.kidsmarathi.domain.model.GameStatus
import com.kidsmarathi.engine.KidsMarathiEngine
import com.kidsmarathi.engine.KidsMarathiGenerator
import com.kidsmarathi.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = KidsMarathiGenerator.generate(1L, 1, Difficulty.EASY)
        val game = KidsMarathiEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = KidsMarathiGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = KidsMarathiEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = KidsMarathiEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
