package com.backgammon.service

import com.backgammon.model.Game
import com.backgammon.model.Player
import com.backgammon.model.PlayerStatistics

class StatisticsService {

    fun calculateStatistics(
        player: Player,
        games: List<Game>
    ): PlayerStatistics {

        val playerGames = games.filter {

            it.whitePlayer.id == player.id ||
                    it.blackPlayer.id == player.id
        }

        val wins = playerGames.count {

            it.winner?.id == player.id
        }

        val totalGames = playerGames.size

        val winRate = if (totalGames == 0) {

            0.0

        } else {

            wins.toDouble() / totalGames * 100
        }

        return PlayerStatistics(
            totalGames = totalGames,
            wins = wins,
            winRate = winRate
        )
    }
}