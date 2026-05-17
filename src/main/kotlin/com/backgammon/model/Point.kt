package com.backgammon.model

class Point(
    val index: Int
) {

    private val checkers = mutableListOf<Checker>()

    fun addChecker(checker: Checker) {
        checkers.add(checker)
    }

    fun removeChecker(): Checker? {
        return if (checkers.isNotEmpty()) {
            checkers.removeLast()
        } else {
            null
        }
    }

    fun getCheckers(): List<Checker> {
        return checkers
    }
}