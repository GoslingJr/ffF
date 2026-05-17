package com.backgammon.service

import com.backgammon.model.*
import com.backgammon.repository.InMemoryGameRepository
import com.backgammon.validator.SimpleMoveValidator
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class GameServiceTest {

    private val gameRepository = InMemoryGameRepository()

    private val validator = SimpleMoveValidator()

    private val gameService = GameService(
        gameRepository,
        validator
    )

    @Test
    fun `create game should save game`() {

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

        val savedGame = gameRepository.findById(
            game.id
        )

        assertNotNull(savedGame)
    }

    @Test
    fun `make valid move should add move to history`() {

        val game = createGame()

        game.board.points[1].addChecker(
            Checker(CheckerColor.WHITE)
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

    @Test
    fun `invalid move should throw exception`() {

        val game = createGame()

        val move = Move(
            from = -1,
            to = 50
        )

        assertThrows(
            IllegalArgumentException::class.java
        ) {

            gameService.makeMove(
                game,
                move
            )
        }
    }

    private fun createGame(): Game {

        val whitePlayer = Player(
            nickname = "White"
        )

        val blackPlayer = Player(
            nickname = "Black"
        )

        return gameService.createGame(
            whitePlayer,
            blackPlayer
        )
    }
    @Test
    fun `finish game should update status and ratings`() {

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

        gameService.finishGame(
            game,
            whitePlayer
        )

        assertEquals(
            GameStatus.FINISHED,
            game.status
        )

        assertEquals(
            whitePlayer,
            game.winner
        )

        assertEquals(
            1025,
            whitePlayer.rating
        )

        assertEquals(
            975,
            blackPlayer.rating
        )
    }
}