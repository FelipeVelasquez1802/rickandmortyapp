package com.test.rickandmortyapp.presentation.character.router

import kotlinx.serialization.Serializable

internal sealed interface CharacterRouter {

    @Serializable
    data object CharacterList : CharacterRouter

    @Serializable
    data class CharacterDetail(val id: Int) : CharacterRouter

    @Serializable
    data object Back : CharacterRouter
}