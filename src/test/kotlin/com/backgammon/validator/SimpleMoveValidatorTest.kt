package com.backgammon.validator

import com.backgammon.model.*
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.util.UUID

class SimpleMoveValidatorTest {

    private val validator = SimpleMoveValidator()

    @Test
    fun `valid move should return true`() {

        val game = createGame()

        val move = Move(
            from = 1,
            to = 5
        )

        val result = validator.validateMove(
            game,
            move
        )

        assertTrue(result)
    }

    @Test
    fun `negative from should return false`() {

        val game = createGame()

        val move = Move(
            from = -1,
            to = 5
        )

        val result = validator.validateMove(
            game,
            move
        )

        assertFalse(result)
    }

    @Test
    fun `too large to should return false`() {

        val game = createGame()

        val move = Move(
            from = 1,
            to = 30
        )

        val result = validator.validateMove(
            game,
            move
        )

        assertFalse(result)
    }

    private fun createGame(): Game {
        val board = Board()

        board.points[1].addChecker(
            Checker(CheckerColor.WHITE)
        )

        return Game(
            id = UUID.randomUUID(),

            whitePlayer = Player(
                nickname = "White"
            ),

            blackPlayer = Player(
                nickname = "Black"
            ),

            board = board,

            movesHistory = mutableListOf(),

            currentTurn = Turn(
                player = Player(
                    nickname = "White"
                ),
                dice = Dice()
            ),

            status = GameStatus.IN_PROGRESS,

            winner = null
        )
    }
    @Test
    fun `move from empty point should return false`() {

        val game = createGame()

        val move = Move(
            from = 10,
            to = 12
        )

        val result = validator.validateMove(
            game,
            move
        )

        assertFalse(result)
    }
}