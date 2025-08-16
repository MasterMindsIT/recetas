package com.nutriweek.app.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.nutriweek.app.core.designsystem.NutriTypography
import com.nutriweek.app.core.model.Day
import com.nutriweek.app.core.model.NutritionTag
import com.nutriweek.app.feature_menu.data.WeeklyEntry

/* ========== BADGES DE ETIQUETAS ========== */

@Composable
fun TagBadge(
    tag: NutritionTag,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        color = colors.secondaryContainer,
        contentColor = colors.onSecondaryContainer,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
            .semantics { contentDescription = "Etiqueta ${tag.title}" }
    ) {
        Text(
            text = tag.title,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun TagBadgesRow(
    tags: Set<NutritionTag>,
    modifier: Modifier = Modifier,
    maxBadges: Int = 3,
    overflowIndicator: Boolean = true
) {
    val items = tags.take(maxBadges)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        items.forEach { TagBadge(it) }
        val remaining = tags.size - items.size
        if (overflowIndicator && remaining > 0) {
            AssistChip(
                onClick = { /* no-op */ },
                label = { Text("+$remaining") },
                shape = RoundedCornerShape(12.dp)
            )
        }
    }
}

/* ========== ETIQUETA DE DÍA (CHIP) ========== */

@Composable
fun DayChip(
    day: Day,
    modifier: Modifier = Modifier,
    selected: Boolean = false
) {
    val bg = if (selected) MaterialTheme.colorScheme.primaryContainer
    else MaterialTheme.colorScheme.surfaceVariant
    val fg = if (selected) MaterialTheme.colorScheme.onPrimaryContainer
    else MaterialTheme.colorScheme.onSurfaceVariant

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .clip(CircleShape)
            .background(bg)
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .semantics { contentDescription = "Día ${day.fullLabel}" }
    ) {
        Text(
            text = day.shortLabel,
            style = MaterialTheme.typography.titleMedium,
            color = fg
        )
    }
}

/* ========== FILA DE TABLA/LISTADO PARA RECETA ========== */

@Composable
fun TableRowRecipeItem(
    day: Day,
    title: String,
    timeMinutes: Int,
    tags: Set<NutritionTag>,
    onPrimaryAction: () -> Unit,
    primaryActionLabel: String = "Ver receta",
    modifier: Modifier = Modifier,
    selectedDay: Day? = null
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        tonalElevation = 1.dp,
        shadowElevation = 0.dp,
        modifier = modifier
            .fillMaxWidth()
            .semantics {
                contentDescription = "Fila ${day.fullLabel}, $title, $timeMinutes minutos"
            }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            // Columna Día
            DayChip(
                day = day,
                selected = selectedDay == day
            )

            Spacer(Modifier.width(12.dp))

            // Columna principal (título + subtítulo + tags)
            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = title,
                    style = NutriTypography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "$timeMinutes min",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                TagBadgesRow(tags = tags)
            }

            Spacer(Modifier.width(12.dp))

            // Acción primaria
            Button(
                onClick = onPrimaryAction,
                modifier = Modifier
                    .heightIn(min = 48.dp) // tamaño accesible
            ) {
                Text(primaryActionLabel)
            }
        }
    }
}

/* ========== LISTA COMPLETA (5 FILAS) ========== */

@Composable
fun WeeklyMenuTable(
    entries: List<WeeklyEntry>,
    selectedDay: Day?,
    onOpenRecipe: (id: String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp)
    ) {
        items(entries, key = { it.recipe.id }) { item ->
            TableRowRecipeItem(
                day = item.day,
                title = item.recipe.title,
                timeMinutes = item.recipe.timeMinutes,
                tags = item.recipe.tags,
                selectedDay = selectedDay,
                onPrimaryAction = { onOpenRecipe(item.recipe.id) }
            )
        }
    }
}


