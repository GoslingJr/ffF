package com.backgammon.service

import com.backgammon.model.*
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.util.UUID

class StatisticsServiceTest {

    private val statisticsService = StatisticsService()

    @Test
    fun `statistics should calculate correctly`() {

        val player = Player(
            nickname = "Alex"
        )

        val opponent = Player(
            nickname = "Bob"
        )

        val game1 = createFinishedGame(
            player,
            opponent,
            player
        )

        val game2 = createFinishedGame(
            player,
            opponent,
            opponent
        )

        val game3 = createFinishedGame(
            player,
            opponent,
            player
        )

        val statistics =
            statisticsService.calculateStatistics(
                player,
                listOf(
                    game1,
                    game2,
                    game3
                )
            )

        assertEquals(
            3,
            statistics.totalGames
        )

        assertEquals(
            2,
            statistics.wins
        )

        assertEquals(
            66.66666666666666,
            statistics.winRate
        )
    }

    private fun createFinishedGame(
        whitePlayer: Player,
        blackPlayer: Player,
        winner: Player
    ): Game {

        return Game(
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

            winner = winner
        )
    }
}