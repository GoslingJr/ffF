package com.backgammon.service

import com.backgammon.model.Game

class RatingService {

    fun updateRatings(game: Game) {

        val winner = game.winner ?: return

        val loser = if (game.whitePlayer.id == winner.id) {

            game.blackPlayer

        } else {

            game.whitePlayer
        }

        winner.rating += 25

        loser.rating -= 25
    }
}