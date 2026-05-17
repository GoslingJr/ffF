package com.backgammon.model

import java.util.UUID

data class Game(

    val id: UUID,

    val whitePlayer: Player,

    val blackPlayer: Player,

    val board: Board,

    val movesHistory: MutableList<Move>,

    var currentTurn: Turn,

    var status: GameStatus,

    var winner: Player?
)