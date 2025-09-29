package com.test.rickandmortyapp.domain.character.repository

import com.test.rickandmortyapp.domain.character.model.Character
import com.test.rickandmortyapp.domain.common.util.Result

interface CharacterRepository {
    suspend fun fetch(): Result<List<Character>>
    suspend fun getById(id: Int): Result<Character>
}
