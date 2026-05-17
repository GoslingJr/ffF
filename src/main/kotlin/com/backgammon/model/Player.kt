package com.backgammon.model

import java.util.UUID

data class Player(

    val id: UUID = UUID.randomUUID(),

    val nickname: String,

    var rating: Int = 1000
)