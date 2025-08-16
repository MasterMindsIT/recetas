package com.nutriweek.app.app.navigation


/**
 * Definición centralizada de rutas y helpers.
 * Usamos constantes y funciones para evitar strings mágicos.
 */
object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val RECOVER = "recover"
    const val MENU = "menu"

    // Detalle de receta con argumento obligatorio {id}
    private const val RECIPE_BASE = "recipe"
    const val RECIPE_ARG_ID = "id"
    const val RECIPE = "$RECIPE_BASE/{$RECIPE_ARG_ID}"

    /** Construye la ruta con el id real de receta, p.ej. recipe/abc123 */
    fun recipe(id: String): String = "$RECIPE_BASE/$id"
}
