package com.backgammon.model

data class GameState(
    val game: Game,
    val availableMoves: List<Move>
)