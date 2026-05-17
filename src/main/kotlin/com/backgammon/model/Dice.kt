package com.backgammon.model

data class Dice(

    var first: Int = 1,

    var second: Int = 1

) {

    fun roll() {

        first = (1..6).random()

        second = (1..6).random()
    }

    fun setValues(
        first: Int,
        second: Int
    ) {

        this.first = first

        this.second = second
    }
}