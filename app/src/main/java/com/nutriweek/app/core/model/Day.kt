package com.nutriweek.app.core.model

/**
 * Días de la minuta: Lunes a Viernes.
 * Incluye número ISO (1=Lunes .. 5=Viernes) y un nombre corto para UI.
 * Nota: más adelante moveremos los literales a strings.xml (paso 20).
 */
enum class Day(
    val isoNumber: Int,
    val shortLabel: String,   // "Lun", "Mar", ...
    val fullLabel: String     // "Lunes", "Martes", ...
) {
    MONDAY(1, "Lun", "Lunes"),
    TUESDAY(2, "Mar", "Martes"),
    WEDNESDAY(3, "Mié", "Miércoles"),
    THURSDAY(4, "Jue", "Jueves"),
    FRIDAY(5, "Vie", "Viernes");

    companion object {
        /** Lista fija en orden Lun–Vie */
        val WEEKDAYS: List<Day> = listOf(MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY)

        /** Por número ISO (1..5) o null si no corresponde */
        fun fromIsoOrNull(iso: Int): Day? = WEEKDAYS.firstOrNull { it.isoNumber == iso }

        /** Por índice 0..4 (útil para combos), lanza si está fuera de rango */
        fun fromIndex(index: Int): Day = WEEKDAYS[index]
    }
}


