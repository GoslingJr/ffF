package com.backgammon.console

import com.backgammon.model.Move
import com.backgammon.service.StatisticsService
import com.backgammon.model.Player
import com.backgammon.repository.InMemoryGameRepository
import com.backgammon.repository.InMemoryPlayerRepository
import com.backgammon.service.GameService
import com.backgammon.validator.SimpleMoveValidator

class ConsoleApp {

    private val playerRepository = InMemoryPlayerRepository()
    private val gameRepository = InMemoryGameRepository()

    private val moveValidator = SimpleMoveValidator()

    private val gameService = GameService(
        gameRepository,
        moveValidator
    )
    private val statisticsService = StatisticsService(

    )

    fun start() {

        while (true) {

            println("=== BACKGAMMON ADMIN ===")

            println("1. Add player")

            println("2. Show players")

            println("3. Create game")

            println("4. Make move")

            println("5. Show games")

            println("6. Finish game")

            println("7. Show player statistics")

            println("0. Exit")

            when (readln()) {

                "1" -> addPlayer()
                "2" -> showPlayers()
                "3" -> createGame()
                "4" -> makeMove()
                "5" -> showGames()
                "6" -> finishGame()
                "7" -> showPlayerStatistics()
                "0" -> return

                else -> println("Unknown command")
            }
        }
    }

    private fun addPlayer() {

        println("Enter nickname:")

        val nickname = readln()

        val player = Player(
            nickname = nickname
        )

        playerRepository.save(player)

        println("Player added")
    }

    private fun showPlayers() {

        val players = playerRepository.findAll()

        if (players.isEmpty()) {
            println("No players")
            return
        }

        players.forEachIndexed { index, player ->

            println(
                "${index + 1}. ${player.nickname} (${player.rating})"
            )
        }
    }

    private fun createGame() {

        val players = playerRepository.findAll()

        if (players.size < 2) {
            println("Need at least 2 players")
            return
        }

        println("Choose white player:")

        players.forEachIndexed { index, player ->
            println("${index + 1}. ${player.nickname}")
        }

        val whiteIndex = readln().toInt() - 1

        println("Choose black player:")

        val blackIndex = readln().toInt() - 1

        val game = gameService.createGame(
            players[whiteIndex],
            players[blackIndex]
        )

        println("Game created: ${game.id}")
    }

    private fun showGames() {

        val games = gameRepository.findAll()

        if (games.isEmpty()) {
            println("No games")
            return
        }

        games.forEach {

            println()
            println("Game: ${it.id}")

            println(
                "${it.whitePlayer.nickname} vs ${it.blackPlayer.nickname}"
            )

            println("Moves count: ${it.movesHistory.size}")
            println("Status: ${it.status}")
        }
    }

    private fun makeMove() {

        val games = gameRepository.findAll()

        if (games.isEmpty()) {
            println("No games")
            return
        }

        games.forEachIndexed { index, game ->

            println(
                "${index + 1}. ${game.whitePlayer.nickname} vs ${game.blackPlayer.nickname}"
            )
        }

        println("Choose game:")

        val gameIndex = readln().toInt() - 1

        println("From point:")

        val from = readln().toInt()

        println("To point:")

        val to = readln().toInt()

        val move = Move(
            from = from,
            to = to
        )

        try {

            gameService.makeMove(
                games[gameIndex],
                move
            )

            println("Move completed")

        } catch (e: Exception) {

            println("Error: ${e.message}")
        }
    }
    private fun finishGame() {

        val games = gameRepository.findAll()

        if (games.isEmpty()) {

            println("No games")

            return
        }

        games.forEachIndexed { index, game ->

            println(
                "${index + 1}. ${game.whitePlayer.nickname} vs ${game.blackPlayer.nickname}"
            )
        }

        println("Choose game:")

        val gameIndex = readln().toInt() - 1

        val game = games[gameIndex]

        println("Choose winner:")

        println("1. ${game.whitePlayer.nickname}")

        println("2. ${game.blackPlayer.nickname}")

        val winnerChoice = readln()

        val winner = if (winnerChoice == "1") {

            game.whitePlayer

        } else {

            game.blackPlayer
        }

        gameService.finishGame(
            game,
            winner
        )

        println("Game finished")

        println(
            "Winner rating: ${winner.rating}"
        )
    }
    private fun showPlayerStatistics() {

        val players = playerRepository.findAll()

        if (players.isEmpty()) {

            println("No players")

            return
        }

        players.forEachIndexed { index, player ->

            println(
                "${index + 1}. ${player.nickname}"
            )
        }

        println("Choose player:")

        val playerIndex = readln().toInt() - 1

        val player = players[playerIndex]

        val statistics =
            statisticsService.calculateStatistics(
                player,
                gameRepository.findAll()
            )

        println()

        println("=== PLAYER STATISTICS ===")

        println("Nickname: ${player.nickname}")

        println("Rating: ${player.rating}")

        println(
            "Total games: ${statistics.totalGames}"
        )

        println(
            "Wins: ${statistics.wins}"
        )

        println(
            "Winrate: ${statistics.winRate}"
        )
    }

}