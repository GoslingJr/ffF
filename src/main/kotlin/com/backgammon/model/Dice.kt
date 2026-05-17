package com.backgammon.model

import kotlin.random.Random

class Dice {

    var first: Int = 1
    var second: Int = 1

    fun roll() {
        first = Random.nextInt(1, 7)
        second = Random.nextInt(1, 7)
    }
}