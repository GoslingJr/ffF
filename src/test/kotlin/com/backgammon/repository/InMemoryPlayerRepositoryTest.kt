package com.backgammon.repository

import com.backgammon.model.Player
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class InMemoryPlayerRepositoryTest {

    private val repository = InMemoryPlayerRepository()

    @Test
    fun `save should store player`() {

        val player = Player(
            nickname = "Alex"
        )

        repository.save(player)

        val found = repository.findById(
            player.id
        )

        assertNotNull(found)
    }

    @Test
    fun `findAll should return all players`() {

        repository.save(
            Player(nickname = "One")
        )

        repository.save(
            Player(nickname = "Two")
        )

        val players = repository.findAll()

        assertEquals(
            2,
            players.size
        )
    }

    @Test
    fun `findById should return correct player`() {

        val player = Player(
            nickname = "Target"
        )

        repository.save(player)

        val found = repository.findById(
            player.id
        )

        assertEquals(
            "Target",
            found?.nickname
        )
    }
}