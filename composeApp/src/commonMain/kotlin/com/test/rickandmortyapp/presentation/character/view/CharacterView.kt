package com.test.rickandmortyapp.presentation.character.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.test.rickandmortyapp.domain.character.model.Character
import com.test.rickandmortyapp.presentation.character.router.CharacterRouter
import com.test.rickandmortyapp.presentation.character.viewmodel.CharacterViewModel
import com.test.rickandmortyapp.presentation.common.util.Dimen
import com.test.rickandmortyapp.presentation.common.view.component.chip.StatusChip
import com.test.rickandmortyapp.presentation.common.view.component.container.ContainerComponent
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CharacterView(
    onRoute: (CharacterRouter) -> Unit
) {
    val viewModel: CharacterViewModel = koinViewModel()
    val uiState by viewModel.state.collectAsStateWithLifecycle()

    ContainerComponent(
        topBar = {
            TopAppBar(
                title = { Text("Characters") }
            )
        },
        loading = uiState.loading,
    ) {
        when {
            uiState.characters.isEmpty() -> EmptyState()
            else -> CharactersContent(
                characters = uiState.characters,
                onAction = { action ->
                    when (action) {
                        is CharacterAction.CharacterItemClick -> onRoute(
                            CharacterRouter.CharacterDetail(
                                id = action.id
                            )
                        )
                    }
                }
            )
        }
    }
}

@Composable
private fun CharactersContent(
    characters: List<Character>,
    onAction: (CharacterAction) -> Unit,
) {
    Column(
        modifier = Modifier.padding(Dimen.paddingMedium),
        verticalArrangement = Arrangement.spacedBy(Dimen.spaceMedium)
    ) {
        characters.forEach { character ->
            CharacterItem(
                character = character,
                onItemClick = {
                    onAction(CharacterAction.CharacterItemClick(character.id))
                }
            )
        }
    }
}

@Composable
private fun EmptyState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "No characters found",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(Dimen.spaceSmall))
            Text(
                text = "Try refreshing the page",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun CharacterItem(
    character: Character,
    onItemClick: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimen.elevationSmall),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        onClick = onItemClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimen.paddingMedium),
            horizontalArrangement = Arrangement.spacedBy(Dimen.spaceMedium)
        ) {
            // Character Image
            AsyncImage(
                model = character.image,
                contentDescription = character.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(Dimen.characterImageSize)
                    .clip(CircleShape)
            )

            // Character Information
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(Dimen.spaceSmall)
            ) {
                // Character Name
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Species and Gender
                Text(
                    text = "${character.species} • ${character.gender}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Status Chip
                StatusChip(status = character.status)
            }
        }
    }
}


private sealed interface CharacterAction {
    data class CharacterItemClick(
        val id: Int,
    ) : CharacterAction
}

@Preview
@Composable
private fun CharacterContentPreview() {
    CharactersContent(
        characters = listOf(
            Character(
                id = 1,
                name = "Rick Sanchez",
                status = "Alive",
                species = "Human",
                type = "",
                gender = "Male",
                image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
                url = "https://rickandmortyapi.com/api/character/1"
            ),
            Character(
                id = 2,
                name = "Morty Smith",
                status = "Alive",
                species = "Human",
                type = "",
                gender = "Male",
                image = "https://rickandmortyapi.com/api/character/avatar/2.jpeg",
                url = "https://rickandmortyapi.com/api/character/2"
            ),
            Character(
                id = 3,
                name = "Summer Smith",
                status = "Alive",
                species = "Human",
                type = "",
                gender = "Female",
                image = "https://rickandmortyapi.com/api/character/avatar/3.jpeg",
                url = "https://rickandmortyapi.com/api/character/3"
            ),
            Character(
                id = 4,
                name = "Beth Smith",
                status = "Alive",
                species = "Human",
                type = "",
                gender = "Female",
                image = "https://rickandmortyapi.com/api/character/avatar/4.jpeg",
                url = "https://rickandmortyapi.com/api/character/4"
            ),
            Character(
                id = 5,
                name = "Jerry Smith",
                status = "Alive",
                species = "Human",
                type = "",
                gender = "Male",
                image = "https://rickandmortyapi.com/api/character/avatar/5.jpeg",
                url = "https://rickandmortyapi.com/api/character/5"
            )
        ),
        onAction = {}
    )
}
