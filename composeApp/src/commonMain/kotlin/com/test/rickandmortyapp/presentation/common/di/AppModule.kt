package com.test.rickandmortyapp.presentation.common.di

import com.test.rickandmortyapp.data.character.repository.CharacterRepositoryImpl
import com.test.rickandmortyapp.data.common.client.HttpClientFactory
import com.test.rickandmortyapp.domain.character.repository.CharacterRepository
import com.test.rickandmortyapp.domain.character.usecase.CharacterUseCase
import com.test.rickandmortyapp.presentation.character.viewmodel.CharacterDetailViewModel
import com.test.rickandmortyapp.presentation.character.viewmodel.CharacterViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val repositoryModule = module {
    // HTTP Client
    single { HttpClientFactory.create() }

    // Repository
    factoryOf(::CharacterRepositoryImpl) {
        bind<CharacterRepository>()
    }
}

val useCaseModule = module {
    factoryOf(::CharacterUseCase)
}

val viewModelModule = module {
    viewModelOf(::CharacterViewModel)
    viewModelOf(::CharacterDetailViewModel)
}

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            repositoryModule,
            useCaseModule,
            viewModelModule
        )
    }
}
