package com.nutriweek.app.feature_recipe.data

import com.nutriweek.app.core.model.Recipe
import com.nutriweek.app.feature_menu.data.WeeklyMenuRepository

/**
 * Contrato de solo lectura para obtener recetas por id.
 * La implementación por defecto usará el repositorio de la minuta semanal.
 */
interface RecipeReadOnlyRepository {
    fun getById(id: String): Recipe?
}

/**
 * Implementación que delega en el WeeklyMenuRepository (fuente en memoria).
 */
class MenuRecipeRepository(
    private val weeklyRepo: WeeklyMenuRepository
) : RecipeReadOnlyRepository {
    override fun getById(id: String): Recipe? = weeklyRepo.getById(id)
}


