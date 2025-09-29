package com.test.rickandmortyapp.domain.character.usecase

import com.test.rickandmortyapp.domain.character.model.Character
import com.test.rickandmortyapp.domain.character.repository.CharacterRepository
import com.test.rickandmortyapp.domain.common.util.Result

class CharacterUseCase(
    private val characterRepository: CharacterRepository
) {

    suspend fun fetchCharacters(): Result<List<Character>> {
        return characterRepository.fetch()
    }

    suspend fun getCharacterById(id: Int): Result<Character> {
        return characterRepository.getById(id)
    }
}
