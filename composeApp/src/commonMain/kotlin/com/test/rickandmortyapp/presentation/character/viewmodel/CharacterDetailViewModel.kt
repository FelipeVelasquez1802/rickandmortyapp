package com.test.rickandmortyapp.presentation.character.viewmodel

import com.test.rickandmortyapp.domain.character.usecase.CharacterUseCase
import com.test.rickandmortyapp.domain.common.exception.DomainException
import com.test.rickandmortyapp.presentation.character.uistate.CharacterDetailWrapper
import com.test.rickandmortyapp.presentation.common.viewmodel.CommonViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext

internal class CharacterDetailViewModel(
    private val id: Int,
    private val useCase: CharacterUseCase,
) : CommonViewModel<CharacterDetailWrapper.UiState, CharacterDetailWrapper.Event>(
    initState = CharacterDetailWrapper.UiState()
) {
    override fun onStart() {
        super.onStart()
        loadCharacter()
    }

    private fun loadCharacter() {
        launch {
            mutableState.update { state ->
                state.copy(loading = true, error = null)
            }

            val result = withContext(Dispatchers.IO) {
                useCase.getCharacterById(id)
            }

            result
                .onSuccess { character ->
                    mutableState.update { state ->
                        state.copy(
                            loading = false,
                            character = character,
                            error = null
                        )
                    }
                }
                .onError { exception ->
                    val errorMessage = when (exception) {
                        is DomainException -> exception.message ?: "Unknown error"
                        else -> "Something went wrong. Please try again."
                    }
                    mutableState.update { state ->
                        state.copy(
                            loading = false,
                            error = errorMessage
                        )
                    }
                }
        }
    }

    fun retry() {
        loadCharacter()
    }
}