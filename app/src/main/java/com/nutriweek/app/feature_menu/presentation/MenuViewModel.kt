package com.nutriweek.app.feature_menu.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutriweek.app.core.model.Day
import com.nutriweek.app.feature_menu.data.InMemoryWeeklyMenuRepository
import com.nutriweek.app.feature_menu.data.WeeklyEntry
import com.nutriweek.app.feature_menu.data.WeeklyMenuRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * Estado inmutable de la pantalla Minuta.
 * - selectedDay: día activo (para resaltar/filtrar si quieres)
 * - entries: tabla con las 5 recetas Lun–Vie
 */
data class MenuUiState(
    val selectedDay: Day,
    val entries: List<WeeklyEntry>
)

class MenuViewModel(
    private val repo: WeeklyMenuRepository = InMemoryWeeklyMenuRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        MenuUiState(
            selectedDay = Day.MONDAY,
            entries = emptyList()
        )
    )
    val uiState: StateFlow<MenuUiState> = _uiState

    /**
     * Evento de navegación de un solo uso hacia detalle de receta.
     * La UI colecta este flujo y hace navController.navigate(Routes.recipe(id)).
     */
    val navigateToRecipe = MutableSharedFlow<String>(extraBufferCapacity = 1)

    init {
        // Carga sincrónica del array en memoria
        val week = repo.getWeeklyMenu()
        _uiState.value = _uiState.value.copy(entries = week)
    }

    fun onDayChange(day: Day) {
        _uiState.value = _uiState.value.copy(selectedDay = day)
    }

    fun onOpenRecipe(id: String) {
        viewModelScope.launch {
            navigateToRecipe.emit(id)
        }
    }
}


