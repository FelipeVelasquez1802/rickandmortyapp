package com.test.rickandmortyapp.domain.character.repository

import com.test.rickandmortyapp.domain.character.model.Character
import com.test.rickandmortyapp.domain.common.exception.NetworkException
import com.test.rickandmortyapp.domain.common.exception.NotFoundException
import com.test.rickandmortyapp.domain.common.util.Result

/**
 * Fake implementation of CharacterRepository for testing
 * Compatible with all KMP targets including iOS
 */
internal class FakeCharacterRepository : CharacterRepository {

    private val characters = listOf(
        Character(
            id = 1,
            name = "Rick Sanchez",
            status = "Alive",
            species = "Human",
            type = "Scientist",
            gender = "Male",
            image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
            url = "https://rickandmortyapi.com/api/character/1"
        ),
        Character(
            id = 2,
            name = "Morty Smith",
            status = "Alive",
            species = "Human",
            type = "",
            gender = "Male",
            image = "https://rickandmortyapi.com/api/character/avatar/2.jpeg",
            url = "https://rickandmortyapi.com/api/character/2"
        )
    )

    var shouldReturnError = false
    var errorToReturn: Throwable = NetworkException("Network error")

    override suspend fun fetch(): Result<List<Character>> {
        return if (shouldReturnError) {
            Result.error(errorToReturn)
        } else {
            Result.success(characters)
        }
    }

    override suspend fun getById(id: Int): Result<Character> {
        return if (shouldReturnError) {
            Result.error(errorToReturn)
        } else {
            val character = characters.find { it.id == id }
            if (character != null) {
                Result.success(character)
            } else {
                Result.error(NotFoundException("Character with ID $id not found"))
            }
        }
    }

    // Helper methods for testing
    fun reset() {
        shouldReturnError = false
        errorToReturn = NetworkException("Network error")
    }

    fun setError(error: Throwable) {
        shouldReturnError = true
        errorToReturn = error
    }
}