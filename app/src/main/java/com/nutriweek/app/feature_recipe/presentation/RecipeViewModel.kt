package com.nutriweek.app.feature_recipe.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutriweek.app.core.model.Recipe
import com.nutriweek.app.feature_menu.data.InMemoryWeeklyMenuRepository
import com.nutriweek.app.feature_menu.data.WeeklyMenuRepository
import com.nutriweek.app.feature_recipe.data.MenuRecipeRepository
import com.nutriweek.app.feature_recipe.data.RecipeReadOnlyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class RecipeUiState(
    val isLoading: Boolean = true,
    val recipe: Recipe? = null,
    val checkedIngredients: Set<Int> = emptySet(), // índices marcados
    val error: String? = null
)

class RecipeViewModel(
    private val repo: RecipeReadOnlyRepository =
        MenuRecipeRepository(weeklyRepo = InMemoryWeeklyMenuRepository())
) : ViewModel() {

    private val _uiState = MutableStateFlow(RecipeUiState())
    val uiState: StateFlow<RecipeUiState> = _uiState

    fun load(id: String) {
        // Si ya está cargada esa receta, evita recargar
        if (_uiState.value.recipe?.id == id && !_uiState.value.isLoading) return

        _uiState.value = RecipeUiState(isLoading = true)
        viewModelScope.launch {
            val rec = repo.getById(id)
            if (rec == null) {
                _uiState.value = RecipeUiState(isLoading = false, error = "Receta no encontrada")
            } else {
                _uiState.value = RecipeUiState(isLoading = false, recipe = rec)
            }
        }
    }

    fun toggleIngredient(index: Int) {
        val current = _uiState.value
        val newSet = current.checkedIngredients.toMutableSet().also {
            if (index in it) it.remove(index) else it.add(index)
        }
        _uiState.value = current.copy(checkedIngredients = newSet)
    }
}


