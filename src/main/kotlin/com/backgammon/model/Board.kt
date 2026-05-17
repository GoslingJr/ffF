package com.backgammon.model

class Board {

    val points = List(24) { Point(it) }

    var whiteBar: Int = 0
    var blackBar: Int = 0

    fun initialize() {

        points[1].addChecker(
            Checker(CheckerColor.WHITE)
        )

        points[1].addChecker(
            Checker(CheckerColor.WHITE)
        )

        points[12].addChecker(
            Checker(CheckerColor.BLACK)
        )

        points[12].addChecker(
            Checker(CheckerColor.BLACK)
        )
    }
}