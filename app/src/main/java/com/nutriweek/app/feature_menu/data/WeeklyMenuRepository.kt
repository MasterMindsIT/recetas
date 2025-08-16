package com.nutriweek.app.feature_menu.data

import com.nutriweek.app.core.model.Day
import com.nutriweek.app.core.model.Difficulty
import com.nutriweek.app.core.model.NutritionTag
import com.nutriweek.app.core.model.Recipe

/**
 * Implementación en memoria: 5 recetas (Lun–Vie) con recomendaciones nutricionales y etiquetas.
 * Cumple el requerimiento de array local sin backend/BD.
 */
class InMemoryWeeklyMenuRepository : WeeklyMenuRepository {

    // Recetas base
    private val rMonday = Recipe(
        id = "r1",
        title = "Ensalada de Quínoa con Verduras",
        timeMinutes = 20,
        difficulty = Difficulty.EASY,
        ingredients = listOf(
            "1 taza de quínoa cocida",
            "1 pepino en cubos",
            "1 tomate en cubos",
            "1/2 pimentón rojo en tiras",
            "Jugo de 1 limón",
            "2 cdas de aceite de oliva",
            "Sal y pimienta al gusto"
        ),
        steps = listOf(
            "Lavar y escurrir la quínoa cocida.",
            "Cortar vegetales y mezclar con la quínoa.",
            "Aliñar con limón, aceite, sal y pimienta.",
            "Refrigerar 10 minutos antes de servir."
        ),
        nutritionTip = "Alta en proteína vegetal y fibra; excelente para comenzar la semana con energía ligera.",
        tags = setOf(NutritionTag.VEGETARIANO, NutritionTag.SIN_GLUTEN, NutritionTag.BAJO_SODIO, NutritionTag.BAJO_AZUCAR, NutritionTag.ALTO_PROTEINA)
    )

    private val rTuesday = Recipe(
        id = "r2",
        title = "Pollo al Horno con Hierbas y Brócoli",
        timeMinutes = 35,
        difficulty = Difficulty.EASY,
        ingredients = listOf(
            "2 pechugas de pollo",
            "1 brócoli en arbolitos",
            "1 cda de orégano",
            "1 cda de romero",
            "2 cdas de aceite de oliva",
            "Sal y pimienta al gusto"
        ),
        steps = listOf(
            "Precalentar el horno a 190°C.",
            "Marinar el pollo con aceite y hierbas.",
            "Hornear 25–30 minutos; añadir brócoli en los últimos 10 minutos.",
            "Servir caliente."
        ),
        nutritionTip = "Fuente magra de proteína; acompañar con brócoli ayuda a sumar fibra y micronutrientes.",
        tags = setOf(NutritionTag.SIN_GLUTEN, NutritionTag.BAJO_AZUCAR, NutritionTag.ALTO_PROTEINA)
    )

    private val rWednesday = Recipe(
        id = "r3",
        title = "Lentejas Guisadas con Zanahoria",
        timeMinutes = 30,
        difficulty = Difficulty.MEDIUM,
        ingredients = listOf(
            "1 taza de lentejas",
            "1 zanahoria en cubos",
            "1/2 cebolla picada",
            "1 diente de ajo",
            "1 hoja de laurel",
            "1 cda de aceite de oliva",
            "Sal, comino y pimienta"
        ),
        steps = listOf(
            "Sofreír cebolla y ajo, añadir zanahoria.",
            "Agregar lentejas, cubrir con agua y laurel.",
            "Cocinar 20–25 minutos hasta tiernas.",
            "Sazonar con sal, comino y pimienta."
        ),
        nutritionTip = "Ricas en hierro y fibra; combinar con vitamina C (p. ej., ensalada de tomate) mejora la absorción.",
        tags = setOf(NutritionTag.VEGETARIANO, NutritionTag.BAJO_AZUCAR, NutritionTag.BAJO_SODIO, NutritionTag.ALTO_PROTEINA)
    )

    private val rThursday = Recipe(
        id = "r4",
        title = "Tortilla de Verduras al Sartén",
        timeMinutes = 15,
        difficulty = Difficulty.EASY,
        ingredients = listOf(
            "3 huevos",
            "1/2 taza de espinaca picada",
            "1/4 taza de champiñones en láminas",
            "1/4 cebolla picada",
            "1 cda de aceite de oliva",
            "Sal y pimienta"
        ),
        steps = listOf(
            "Batir huevos y salpimentar.",
            "Saltear cebolla y champiñones, agregar espinaca.",
            "Verter huevos y cocinar a fuego medio hasta cuajar.",
            "Doblar y servir."
        ),
        nutritionTip = "Aporta proteína y vitaminas; controla la sal si necesitas dieta baja en sodio.",
        tags = setOf(NutritionTag.BAJO_AZUCAR, NutritionTag.ALTO_PROTEINA)
    )

    private val rFriday = Recipe(
        id = "r5",
        title = "Pescado a la Plancha con Ensalada Mixta",
        timeMinutes = 18,
        difficulty = Difficulty.EASY,
        ingredients = listOf(
            "2 filetes de pescado blanco",
            "Jugo de 1/2 limón",
            "1 cda de aceite de oliva",
            "Mezcla de hojas verdes",
            "1 tomate en gajos",
            "Sal y pimienta"
        ),
        steps = listOf(
            "Sazonar el pescado con limón, sal y pimienta.",
            "Cocinar a la plancha 3–4 minutos por lado.",
            "Acompañar con ensalada aliñada con aceite y limón."
        ),
        nutritionTip = "Grasa saludable y proteína de alta calidad; ideal para un cierre de semana liviano.",
        tags = setOf(NutritionTag.SIN_GLUTEN, NutritionTag.BAJO_AZUCAR, NutritionTag.ALTO_PROTEINA)
    )

    // Mapeo Lun–Vie → receta
    private val week: List<WeeklyEntry> = listOf(
        WeeklyEntry(Day.MONDAY, rMonday),
        WeeklyEntry(Day.TUESDAY, rTuesday),
        WeeklyEntry(Day.WEDNESDAY, rWednesday),
        WeeklyEntry(Day.THURSDAY, rThursday),
        WeeklyEntry(Day.FRIDAY, rFriday)
    )

    override fun getWeeklyMenu(): List<WeeklyEntry> = week

    override fun getById(id: String): Recipe? = week.firstOrNull { it.recipe.id == id }?.recipe
}


