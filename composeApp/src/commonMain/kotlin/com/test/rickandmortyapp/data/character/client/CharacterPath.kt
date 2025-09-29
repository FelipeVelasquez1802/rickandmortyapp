package com.test.rickandmortyapp.data.character.client

internal sealed class CharacterPath(val path: String) {
    data object Character : CharacterPath(path = "character")
    data class CharacterById(
        private val id: Int,
    ) : CharacterPath(path = "character/$id")
}