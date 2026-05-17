package com.backgammon.validator

import com.backgammon.model.Game
import com.backgammon.model.Move

interface MoveValidator {

    fun validateMove(
        game: Game,
        move: Move
    ): Boolean
}