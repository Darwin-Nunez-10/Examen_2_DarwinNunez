package com.moviles.paninitickets.domain.model

enum class TicketStatus(val label: String) {
    ABIERTO("Abierto"),
    EN_PROGRESO("En progreso"),
    RESUELTO("Resuelto"),
    CERRADO("Cerrado");

    companion object {
        fun fromApi(value: String?): TicketStatus =
            entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: ABIERTO
    }
}
