package com.moviles.paninitickets.domain.model

enum class Priority(val label: String, val weight: Int) {
    BAJA("Baja", 1),
    MEDIA("Media", 2),
    ALTA("Alta", 3);

    companion object {
        fun fromApi(value: String?): Priority =
            entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: BAJA
    }
}
