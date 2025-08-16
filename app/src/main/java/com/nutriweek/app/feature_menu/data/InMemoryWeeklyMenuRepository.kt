package com.nutriweek.app.feature_menu.data

import com.nutriweek.app.core.model.Day
import com.nutriweek.app.core.model.Recipe

/**
 * Entrada de la minuta: un día y su receta asociada.
 * Es específica de la feature "menu".
 */
data class WeeklyEntry(
    val day: Day,
    val recipe: Recipe
)

/**
 * Contrato del repositorio de la minuta semanal.
 */
interface WeeklyMenuRepository {
    /** Devuelve exactamente 5 entradas (Lun–Vie), en orden. */
    fun getWeeklyMenu(): List<WeeklyEntry>

    /** Busca una receta por id dentro de la minuta. */
    fun getById(id: String): Recipe?
}


