package com.moviles.paninitickets.domain.model

enum class TicketCategory(val label: String) {
    PROVEEDOR("Proveedor"),
    INVENTARIO("Inventario"),
    DISTRIBUCION("Distribución"),
    LOGISTICA("Logística"),
    SOPORTE("Soporte");

    companion object {
        fun fromApi(value: String?): TicketCategory =
            entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: SOPORTE
    }
}
