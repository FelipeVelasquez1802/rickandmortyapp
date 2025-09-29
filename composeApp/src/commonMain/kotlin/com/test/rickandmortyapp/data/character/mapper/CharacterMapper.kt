package com.test.rickandmortyapp.data.character.mapper

import com.test.rickandmortyapp.data.character.dto.CharacterDto
import com.test.rickandmortyapp.domain.character.model.Character

internal object CharacterMapper {
    fun toDomain(data: CharacterDto): Character = Character(
        id = data.id,
        name = data.name,
        status = data.status,
        species = data.species,
        type = data.type,
        gender = data.gender,
        image = data.image,
        url = data.url
    )

    fun toDomainList(dataList: List<CharacterDto>): List<Character> {
        return dataList.map { toDomain(it) }
    }
}
