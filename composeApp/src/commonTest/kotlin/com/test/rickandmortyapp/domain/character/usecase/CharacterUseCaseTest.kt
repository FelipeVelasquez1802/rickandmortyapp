package com.test.rickandmortyapp.domain.character.usecase

import com.test.rickandmortyapp.domain.character.model.Character
import com.test.rickandmortyapp.domain.character.repository.FakeCharacterRepository
import com.test.rickandmortyapp.domain.common.exception.NetworkException
import com.test.rickandmortyapp.domain.common.exception.NotFoundException
import com.test.rickandmortyapp.domain.common.util.Result
import kotlinx.coroutines.test.runTest
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class CharacterUseCaseTest {

    private lateinit var fakeRepository: FakeCharacterRepository
    private lateinit var useCase: CharacterUseCase

    @BeforeTest
    fun setup() {
        fakeRepository = FakeCharacterRepository()
        useCase = CharacterUseCase(fakeRepository)
    }

    @AfterTest
    fun tearDown() {
        fakeRepository.reset()
    }

    @Test
    fun `fetchCharacters should return success when repository succeeds`() = runTest {
        // When
        val result = useCase.fetchCharacters()

        // Then
        assertIs<Result.Success<List<Character>>>(result)
        assertEquals(2, result.data.size)
        assertEquals("Rick Sanchez", result.data[0].name)
        assertEquals("Morty Smith", result.data[1].name)
    }

    @Test
    fun `fetchCharacters should return error when repository fails`() = runTest {
        // Given
        val exception = NetworkException("Network error")
        fakeRepository.setError(exception)

        // When
        val result = useCase.fetchCharacters()

        // Then
        assertIs<Result.Error>(result)
        assertEquals(exception, result.exception)
    }

    @Test
    fun `getCharacterById should return character when it exists`() = runTest {
        // Given
        val characterId = 1

        // When
        val result = useCase.getCharacterById(characterId)

        // Then
        assertIs<Result.Success<Character>>(result)
        assertEquals(1, result.data.id)
        assertEquals("Rick Sanchez", result.data.name)
    }

    @Test
    fun `getCharacterById should return error when character not found`() = runTest {
        // Given
        val characterId = 999

        // When
        val result = useCase.getCharacterById(characterId)

        // Then
        assertIs<Result.Error>(result)
        assertTrue(result.exception is NotFoundException)
        assertTrue(result.exception.message!!.contains("999"))
    }

    @Test
    fun `getCharacterById should return error when repository fails`() = runTest {
        // Given
        val characterId = 1
        val exception = NetworkException("Network error")
        fakeRepository.setError(exception)

        // When
        val result = useCase.getCharacterById(characterId)

        // Then
        assertIs<Result.Error>(result)
        assertEquals(exception, result.exception)
    }
}