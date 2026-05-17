package com.backgammon.service

import com.backgammon.model.*
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.util.UUID

class RatingServiceTest {

    private val ratingService = RatingService()

    @Test
    fun `winner should gain rating and loser should lose rating`() {

        val whitePlayer = Player(
            nickname = "White"
        )

        val blackPlayer = Player(
            nickname = "Black"
        )

        val game = Game(
            id = UUID.randomUUID(),

            whitePlayer = whitePlayer,

            blackPlayer = blackPlayer,

            board = Board(),

            movesHistory = mutableListOf(),

            currentTurn = Turn(
                player = whitePlayer,
                dice = Dice()
            ),

            status = GameStatus.FINISHED,

            winner = whitePlayer
        )

        ratingService.updateRatings(game)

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