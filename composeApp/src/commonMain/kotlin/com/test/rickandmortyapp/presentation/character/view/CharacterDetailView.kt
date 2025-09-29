package com.test.rickandmortyapp.presentation.character.view

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.test.rickandmortyapp.domain.character.model.Character
import com.test.rickandmortyapp.presentation.character.router.CharacterRouter
import com.test.rickandmortyapp.presentation.character.viewmodel.CharacterDetailViewModel
import com.test.rickandmortyapp.presentation.common.util.Dimen
import com.test.rickandmortyapp.presentation.common.view.component.chip.StatusChip
import com.test.rickandmortyapp.presentation.common.view.component.container.ContainerComponent
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import rickandmortyapp.composeapp.generated.resources.Res
import rickandmortyapp.composeapp.generated.resources.baseline_arrow_back_24

@Composable
internal fun CharacterDetailView(
    id: Int,
    onRoute: (CharacterRouter) -> Unit,
) {
    val viewModel: CharacterDetailViewModel = koinViewModel(
        parameters = { parametersOf(id) }
    )
    val state by viewModel.state.collectAsStateWithLifecycle()

    CharacterDetailContent(
        character = state.character,
        isLoading = state.loading,
        error = state.error,
        onAction = { action ->
            when (action) {
                CharacterDetailAction.Back -> onRoute(CharacterRouter.Back)
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CharacterDetailContent(
    character: Character?,
    isLoading: Boolean,
    error: String?,
    onAction: (CharacterDetailAction) -> Unit,
) {
    ContainerComponent(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = { onAction(CharacterDetailAction.Back) }) {
                        Icon(
                            painter = painterResource(Res.drawable.baseline_arrow_back_24),
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) {
        when {
            isLoading -> LoadingState()
            error != null -> ErrorState(
                errorMessage = error,
                onRetry = { onAction(CharacterDetailAction.Back) }
            )
            character != null -> CharacterDetailItem(character = character)
            else -> ErrorState(
                errorMessage = "Character not found",
                onRetry = { onAction(CharacterDetailAction.Back) }
            )
        }
    }
}

@Composable
private fun CharacterDetailItem(character: Character) {
    var isVisible by remember { mutableStateOf(false) }

    LaunchedEffect(character) {
        delay(100)
        isVisible = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // Hero Section with Image and Name
        Box(modifier = Modifier.fillMaxWidth()) {
            // Character Image
            if (isVisible) {
                AsyncImage(
                    model = character.image,
                    contentDescription = character.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(Dimen.characterDetailImageHeight)
                        .clip(RoundedCornerShape(bottomStart = Dimen.cornerRadiusXLarge, bottomEnd = Dimen.cornerRadiusXLarge))
                )
            }

            // Gradient Overlay for better text readability
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Dimen.characterDetailImageHeight)
                    .clip(RoundedCornerShape(bottomStart = Dimen.cornerRadiusXLarge, bottomEnd = Dimen.cornerRadiusXLarge))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.7f)
                            ),
                            startY = Dimen.characterDetailImageHeight.value * 0.5f
                        )
                    )
            )

            // Character Name Overlay
            if (isVisible) {
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(Dimen.paddingLarge),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Spacer(modifier = Modifier.height(Dimen.spaceLarge))

        // Character Information Cards
        if (isVisible) {
            Column(
                modifier = Modifier.padding(horizontal = Dimen.paddingMedium),
                verticalArrangement = Arrangement.spacedBy(Dimen.spaceMedium)
            ) {
                InfoCard(
                    title = "Status",
                    content = { StatusChip(character.status) }
                )

                InfoCard(
                    title = "Species",
                    content = {
                        Text(
                            text = character.species,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium
                        )
                    }
                )

                InfoCard(
                    title = "Gender",
                    content = {
                        Text(
                            text = character.gender,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium
                        )
                    }
                )

                if (character.type.isNotEmpty()) {
                    InfoCard(
                        title = "Type",
                        content = {
                            Text(
                                text = character.type,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(Dimen.spaceLarge))
    }
}

@Composable
private fun InfoCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimen.elevationSmall),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(Dimen.cornerRadiusMedium)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimen.paddingMedium),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            content()
        }
    }
}

@Composable
private fun LoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Dimen.spaceMedium)
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(Dimen.iconSizeXLarge),
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Loading character...",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ErrorState(
    errorMessage: String,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Dimen.spaceMedium)
        ) {
            // Error Icon
            Surface(
                modifier = Modifier.size(Dimen.iconSizeXLarge + Dimen.spaceLarge),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.errorContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "😵",
                        style = MaterialTheme.typography.headlineLarge
                    )
                }
            }

            Text(
                text = "Oops!",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = errorMessage,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(Dimen.spaceSmall))

            Surface(
                onClick = onRetry,
                shape = RoundedCornerShape(Dimen.cornerRadiusMedium),
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "Go Back",
                    modifier = Modifier.padding(
                        horizontal = Dimen.paddingLarge,
                        vertical = Dimen.paddingMedium
                    ),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

private sealed interface CharacterDetailAction {
    data object Back : CharacterDetailAction
}

@Preview
@Composable
private fun CharacterDetailViewPreview() {
    MaterialTheme {
        CharacterDetailContent(
            character = Character(
                id = 1,
                name = "Rick Sanchez",
                status = "Alive",
                species = "Human",
                type = "Scientist",
                gender = "Male",
                image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
                url = "https://rickandmortyapi.com/api/character/1"
            ),
            isLoading = false,
            error = null,
            onAction = {}
        )
    }
}

@Preview
@Composable
private fun CharacterDetailLoadingPreview() {
    MaterialTheme {
        CharacterDetailContent(
            character = null,
            isLoading = true,
            error = null,
            onAction = {}
        )
    }
}

@Preview
@Composable
private fun CharacterDetailErrorPreview() {
    MaterialTheme {
        CharacterDetailContent(
            character = null,
            isLoading = false,
            error = "Character not found in this dimension",
            onAction = {}
        )
    }
}