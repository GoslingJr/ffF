package com.backgammon.system

import com.backgammon.model.*
import com.backgammon.repository.InMemoryGameRepository
import com.backgammon.repository.InMemoryPlayerRepository
import com.backgammon.service.GameService
import com.backgammon.validator.SimpleMoveValidator
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test

class BackgammonSystemTest {

    private val playerRepository = InMemoryPlayerRepository()

    private val gameRepository = InMemoryGameRepository()

    private val validator = SimpleMoveValidator()

    private val gameService = GameService(
        gameRepository,
        validator
    )

    @Test
    fun `full application scenario should work`() {

        val whitePlayer = Player(
            nickname = "Alice"
        )

        val blackPlayer = Player(
            nickname = "Bob"
        )

        playerRepository.save(whitePlayer)

        playerRepository.save(blackPlayer)

        assertEquals(
            2,
            playerRepository.findAll().size
        )

        val game = gameService.createGame(
            whitePlayer,
            blackPlayer
        )

        assertNotNull(
            gameRepository.findById(game.id)
        )

        // Добавляем шашки вручную
        game.board.points[1].addChecker(
            Checker(CheckerColor.WHITE)
        )

        game.board.points[3].addChecker(
            Checker(CheckerColor.WHITE)
        )

        // Первый ход: 1 -> 3
        game.currentTurn.dice.setValues(2, 4)

        gameService.makeMove(
            game,
            Move(
                from = 1,
                to = 3
            )
        )

        // Второй ход: 3 -> 7
        game.currentTurn.dice.setValues(4, 1)

        gameService.makeMove(
            game,
            Move(
                from = 3,
                to = 7
            )
        )

        assertEquals(
            2,
            game.movesHistory.size
        )
    }
}