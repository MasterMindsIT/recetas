package com.nutriweek.app.core.model

/**
 * Modelo de Receta usado por la app.
 * Lo mantenemos simple y serializable si mañana quisieras persistirlo/cargarlo.
 */
data class Recipe(
    val id: String,
    val title: String,
    val timeMinutes: Int,
    val difficulty: Difficulty,
    val ingredients: List<String>,
    val steps: List<String>,
    val nutritionTip: String,
    val tags: Set<NutritionTag>
)

enum class Difficulty(val label: String) {
    EASY("Fácil"),
    MEDIUM("Media"),
    HARD("Difícil")
}


