package com.test.rickandmortyapp.presentation.character.uistate

import com.test.rickandmortyapp.domain.character.model.Character

internal sealed interface CharacterDetailWrapper {
    data class UiState(
        val loading: Boolean = false,
        val character: Character? = null,
        val error: String? = null
    )

    sealed interface Event {
        data object NavigateBack : Event
    }
}