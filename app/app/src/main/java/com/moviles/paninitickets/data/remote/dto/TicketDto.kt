package com.moviles.paninitickets.data.remote.dto

import com.moviles.paninitickets.domain.model.Priority
import com.moviles.paninitickets.domain.model.Ticket
import com.moviles.paninitickets.domain.model.TicketCategory
import com.moviles.paninitickets.domain.model.TicketStatus

data class TicketDto(
    val id: String,
    val title: String,
    val description: String,
    val priority: String,
    val status: String,
    val provider: String,
    val category: String,
    val createdAt: String
)

fun TicketDto.toDomain(): Ticket =
    Ticket(
        id = id,
        title = title,
        description = description,
        priority = Priority.fromApi(priority),
        status = TicketStatus.fromApi(status),
        provider = provider,
        category = TicketCategory.fromApi(category),
        createdAt = createdAt
    )

fun Ticket.toDto(): TicketDto =
    TicketDto(
        id = id,
        title = title,
        description = description,
        priority = priority.name,
        status = status.name,
        provider = provider,
        category = category.name,
        createdAt = createdAt
    )
