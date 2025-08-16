package com.nutriweek.app.core.model

/**
 * Etiquetas nutricionales que podremos mostrar como "badges" en UI
 * y usar en filtros simples.
 * Nota: luego moveremos los títulos a strings.xml si lo deseas.
 */
enum class NutritionTag(val title: String) {
    VEGETARIANO("Vegetariano"),
    SIN_GLUTEN("Sin gluten"),
    BAJO_SODIO("Bajo sodio"),
    BAJO_AZUCAR("Bajo azúcar"),
    ALTO_PROTEINA("Alto en proteína");
}


