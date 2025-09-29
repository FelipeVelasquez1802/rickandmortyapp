package com.test.rickandmortyapp.presentation.character.viewmodel

import com.test.rickandmortyapp.domain.character.usecase.CharacterUseCase
import com.test.rickandmortyapp.domain.common.exception.DomainException
import com.test.rickandmortyapp.domain.common.util.Result
import com.test.rickandmortyapp.presentation.character.uistate.CharacterWrapper
import com.test.rickandmortyapp.presentation.common.viewmodel.CommonViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext

internal class CharacterViewModel(
    private val useCase: CharacterUseCase,
) : CommonViewModel<CharacterWrapper.UiState, CharacterWrapper.Event>(
    initState = CharacterWrapper.UiState()
) {

    override fun onStart() {
        super.onStart()
        fetchCharacters()
    }

    private fun fetchCharacters() {
        launch {
            mutableState.update { state ->
                state.copy(loading = true, error = null)
            }

            val result = withContext(Dispatchers.IO) {
                useCase.fetchCharacters()
            }

            result
                .onSuccess { characters ->
                    mutableState.update { state ->
                        state.copy(
                            loading = false,
                            characters = characters,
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
        fetchCharacters()
    }
}