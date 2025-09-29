package com.test.rickandmortyapp.presentation.common.view.component.chip

import androidx.compose.foundation.layout.height
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.test.rickandmortyapp.presentation.common.util.Dimen


@Composable
internal fun StatusChip(status: String) {
    val (containerColor, contentColor) = when (StatusChipType.fromString(status)) {
        StatusChipType.ALIVE -> Color(0xFF4CAF50) to Color.White
        StatusChipType.DEAD -> Color(0xFFF44336) to Color.White
        else -> Color(0xFF9E9E9E) to Color.White
    }

    FilterChip(
        selected = false,
        onClick = { },
        label = {
            Text(
                text = status,
                style = MaterialTheme.typography.labelSmall,
                color = contentColor
            )
        },
        colors = FilterChipDefaults.filterChipColors(
            containerColor = containerColor
        ),
        modifier = Modifier.height(Dimen.buttonHeight / 2)
    )
}

private enum class StatusChipType {
    ALIVE,
    DEAD,
    NONE,
    ;

    companion object {
        fun fromString(value: String) = entries.find {
            it.name.equals(value, ignoreCase = true)
        } ?: NONE
    }
}