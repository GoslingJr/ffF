package com.backgammon.integration

import com.backgammon.model.Move
import com.backgammon.model.Player
import com.backgammon.repository.InMemoryGameRepository
import com.backgammon.service.GameService
import com.backgammon.validator.SimpleMoveValidator
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test

class GameFlowIntegrationTest {

    private val gameRepository = InMemoryGameRepository()

    private val validator = SimpleMoveValidator()

    private val gameService = GameService(
        gameRepository,
        validator
    )

    @Test
    fun `full game flow should work`() {

        val whitePlayer = Player(
            nickname = "White"
        )

        val blackPlayer = Player(
            nickname = "Black"
        )

        val game = gameService.createGame(
            whitePlayer,
            blackPlayer
        )

        assertNotNull(
            gameRepository.findById(game.id)
        )

        val move = Move(
            from = 1,
            to = 5
        )

        gameService.makeMove(
            game,
            move
        )

        assertEquals(
            1,
            game.movesHistory.size
        )
    }
}