package com.backgammon.validator

import com.backgammon.model.Game
import com.backgammon.model.Move

class SimpleMoveValidator : MoveValidator {

    override fun validateMove(
        game: Game,
        move: Move
    ): Boolean {

        if (move.from !in 0..23) {
            return false
        }

        if (move.to !in 0..23) {
            return false
        }

        if (move.from == move.to) {
            return false
        }

        val fromPoint = game.board.points[move.from]

        if (fromPoint.getCheckers().isEmpty()) {
            return false
        }

        return true
    }
}