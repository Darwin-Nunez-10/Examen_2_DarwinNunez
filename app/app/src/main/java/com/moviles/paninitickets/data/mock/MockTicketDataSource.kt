package com.moviles.paninitickets.data.mock

import com.moviles.paninitickets.domain.model.Priority
import com.moviles.paninitickets.domain.model.Ticket
import com.moviles.paninitickets.domain.model.TicketCategory
import com.moviles.paninitickets.domain.model.TicketStatus

object MockTicketDataSource {

    fun initialTickets(): List<Ticket> = listOf(
        Ticket(
            id = "TCK-1001",
            title = "Faltante de sobres en pedido de Tosty",
            description = "Tosty reporta 1.200 sobres faltantes en la entrega destinada a los " +
                "puntos de venta de Heredia. Afecta la reposición de 8 sucursales.",
            priority = Priority.ALTA,
            status = TicketStatus.ABIERTO,
            provider = "Tosty",
            category = TicketCategory.INVENTARIO,
            createdAt = "2026-02-10"
        ),
        Ticket(
            id = "TCK-1002",
            title = "Retraso en entrega de paquetes especiales de Zucaritas",
            description = "Zucaritas confirmó un retraso de 5 días en los paquetes de la edición " +
                "especial. Se requiere reprogramar la entrega a los distribuidores.",
            priority = Priority.MEDIA,
            status = TicketStatus.EN_PROGRESO,
            provider = "Zucaritas",
            category = TicketCategory.LOGISTICA,
            createdAt = "2026-02-22"
        ),
        Ticket(
            id = "TCK-1003",
            title = "Cromos duplicados en lote de Teletica",
            description = "El punto de venta de Alajuela reporta alta duplicidad de cromos en el " +
                "lote distribuido por Teletica. Posible error de empaque en origen.",
            priority = Priority.MEDIA,
            status = TicketStatus.ABIERTO,
            provider = "Teletica",
            category = TicketCategory.PROVEEDOR,
            createdAt = "2026-03-05"
        ),
        Ticket(
            id = "TCK-1004",
            title = "Error en ruta de reparto de Tosty a zona caribe",
            description = "La ruta de Tosty hacia Limón quedó sin transportista asignado. " +
                "Pedidos pendientes de despacho para 5 distribuidores autorizados.",
            priority = Priority.ALTA,
            status = TicketStatus.ABIERTO,
            provider = "Tosty",
            category = TicketCategory.DISTRIBUCION,
            createdAt = "2026-03-18"
        ),
        Ticket(
            id = "TCK-1005",
            title = "Diferencia de inventario en bodega de Zucaritas",
            description = "El conteo físico de Zucaritas no coincide con el sistema: 340 álbumes " +
                "de diferencia. Se solicita auditoría de entradas y salidas.",
            priority = Priority.BAJA,
            status = TicketStatus.EN_PROGRESO,
            provider = "Zucaritas",
            category = TicketCategory.INVENTARIO,
            createdAt = "2026-04-02"
        ),
        Ticket(
            id = "TCK-1006",
            title = "Solicitud de acceso al portal para Teletica",
            description = "Teletica requiere credenciales para el portal interno de seguimiento " +
                "de pedidos del nuevo punto de distribución en Puntarenas.",
            priority = Priority.BAJA,
            status = TicketStatus.RESUELTO,
            provider = "Teletica",
            category = TicketCategory.SOPORTE,
            createdAt = "2026-04-20"
        )
    )
}
