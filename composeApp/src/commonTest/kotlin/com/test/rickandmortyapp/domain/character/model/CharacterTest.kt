package com.test.rickandmortyapp.domain.character.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class CharacterTest {

    @Test
    fun `character should be created with correct properties`() {
        // Given
        val character = Character(
            id = 1,
            name = "Rick Sanchez",
            status = "Alive",
            species = "Human",
            type = "Scientist",
            gender = "Male",
            image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
            url = "https://rickandmortyapi.com/api/character/1"
        )

        // Then
        assertEquals(1, character.id)
        assertEquals("Rick Sanchez", character.name)
        assertEquals("Alive", character.status)
        assertEquals("Human", character.species)
        assertEquals("Scientist", character.type)
        assertEquals("Male", character.gender)
        assertEquals("https://rickandmortyapi.com/api/character/avatar/1.jpeg", character.image)
        assertEquals("https://rickandmortyapi.com/api/character/1", character.url)
    }

    @Test
    fun `characters with same properties should be equal`() {
        // Given
        val character1 = Character(
            id = 1,
            name = "Rick Sanchez",
            status = "Alive",
            species = "Human",
            type = "Scientist",
            gender = "Male",
            image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
            url = "https://rickandmortyapi.com/api/character/1"
        )

        val character2 = Character(
            id = 1,
            name = "Rick Sanchez",
            status = "Alive",
            species = "Human",
            type = "Scientist",
            gender = "Male",
            image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
            url = "https://rickandmortyapi.com/api/character/1"
        )

        // Then
        assertEquals(character1, character2)
        assertEquals(character1.hashCode(), character2.hashCode())
    }

    @Test
    fun `characters with different ids should not be equal`() {
        // Given
        val character1 = Character(
            id = 1,
            name = "Rick Sanchez",
            status = "Alive",
            species = "Human",
            type = "Scientist",
            gender = "Male",
            image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
            url = "https://rickandmortyapi.com/api/character/1"
        )

        val character2 = character1.copy(id = 2)

        // Then
        assertNotEquals(character1, character2)
    }

    @Test
    fun `character copy should create new instance with updated properties`() {
        // Given
        val originalCharacter = Character(
            id = 1,
            name = "Rick Sanchez",
            status = "Alive",
            species = "Human",
            type = "Scientist",
            gender = "Male",
            image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
            url = "https://rickandmortyapi.com/api/character/1"
        )

        // When
        val updatedCharacter = originalCharacter.copy(status = "Dead")

        // Then
        assertEquals("Alive", originalCharacter.status)
        assertEquals("Dead", updatedCharacter.status)
        assertEquals(originalCharacter.id, updatedCharacter.id)
        assertEquals(originalCharacter.name, updatedCharacter.name)
    }
}