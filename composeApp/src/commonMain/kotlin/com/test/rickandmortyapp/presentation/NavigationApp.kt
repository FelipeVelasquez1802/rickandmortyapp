package com.test.rickandmortyapp.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.test.rickandmortyapp.presentation.character.router.CharacterRouter
import com.test.rickandmortyapp.presentation.character.view.CharacterDetailView
import com.test.rickandmortyapp.presentation.character.view.CharacterView

@Composable
internal fun NavigationApp() {
    val navController = rememberNavController()

    fun onRoute(
        route: CharacterRouter
    ) {
        when (route) {
            is CharacterRouter.CharacterDetail -> navController
                .navigate(CharacterRouter.CharacterDetail(id = route.id))

            else -> navController.popBackStack()
        }
    }

    NavHost(
        navController = navController,
        startDestination = CharacterRouter.CharacterList
    ) {
        composable<CharacterRouter.CharacterList> {
            CharacterView(
                onRoute = { onRoute(it) }
            )
        }
        composable<CharacterRouter.CharacterDetail> { backStackEntry ->
            val id = backStackEntry.toRoute<CharacterRouter.CharacterDetail>().id
            CharacterDetailView(
                id = id,
                onRoute = { onRoute(it) }
            )
        }
    }
}
