package com.test.rickandmortyapp.presentation.character.uistate

import com.test.rickandmortyapp.domain.character.model.Character

internal sealed interface CharacterWrapper {
    data class UiState(
        val loading: Boolean = false,
        val characters: List<Character> = emptyList(),
        val error: String? = null
    )

    sealed interface Event {
        data object Retry : Event
    }
}