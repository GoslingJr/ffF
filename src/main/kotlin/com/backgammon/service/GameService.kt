package com.backgammon.service

import com.backgammon.model.*
import com.backgammon.repository.GameRepository
import com.backgammon.validator.MoveValidator
import java.util.UUID

class GameService(
    private val gameRepository: GameRepository,
    private val moveValidator: MoveValidator
) {

    private val ratingService = RatingService()

    fun createGame(
        whitePlayer: Player,
        blackPlayer: Player
    ): Game {

        val board = Board()

        board.initialize()

        val game = Game(
            id = UUID.randomUUID(),

            whitePlayer = whitePlayer,

            blackPlayer = blackPlayer,

            board = board,

            movesHistory = mutableListOf(),

            currentTurn = Turn(
                player = whitePlayer,
                dice = Dice()
            ),

            status = GameStatus.IN_PROGRESS,

            winner = null
        )

        gameRepository.save(game)

        return game
    }

    fun makeMove(
        game: Game,
        move: Move
    ) {

        val isValid = moveValidator.validateMove(
            game,
            move
        )

        if (!isValid) {
            throw IllegalArgumentException(
                "Invalid move"
            )
        }

        game.movesHistory.add(move)

        gameRepository.save(game)
    }

    fun finishGame(
        game: Game,
        winner: Player
    ) {

        game.status = GameStatus.FINISHED

        game.winner = winner

        ratingService.updateRatings(game)

        gameRepository.save(game)
    }
}