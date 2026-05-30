package com.moviles.paninitickets.data.repository

import com.moviles.paninitickets.data.mock.MockTicketDataSource
import com.moviles.paninitickets.domain.model.Priority
import com.moviles.paninitickets.domain.model.Ticket
import com.moviles.paninitickets.domain.model.TicketCategory
import com.moviles.paninitickets.domain.model.TicketStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TicketRepository {

    private val _tickets = MutableStateFlow(sortedByPriority(MockTicketDataSource.initialTickets()))

    val tickets: StateFlow<List<Ticket>> = _tickets.asStateFlow()

    //Function to add tickets
    fun addTicket(
        title: String,
        description: String,
        priority: Priority,
        provider: String,
        category: TicketCategory
    ) {
        val newTicket = Ticket(
            id = generateId(),
            title = title,
            description = description,
            priority = priority,
            status = TicketStatus.ABIERTO,
            provider = provider,
            category = category,
            createdAt = today()
        )

        _tickets.value = sortedByPriority(_tickets.value + newTicket)
    }
    // Update Tickets
    fun updateStatus(id: String, status: TicketStatus) {
        _tickets.value = sortedByPriority(
            _tickets.value.map { ticket ->
                if (ticket.id == id) ticket.copy(status = status) else ticket
            }
        )
    }
    //Up the ticket filtered by priority
    fun updatePriority(id: String, priority: Priority) {
        _tickets.value = sortedByPriority(
            _tickets.value.map { ticket ->
                if (ticket.id == id) ticket.copy(priority = priority) else ticket
            }
        )
    }

    private fun sortedByPriority(tickets: List<Ticket>): List<Ticket> =
        tickets.sortedByDescending { it.priority.weight }

    private fun generateId(): String =
        "TCK-${System.currentTimeMillis().toString().takeLast(6)}"

    private fun today(): String {
        val formatter = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US)
        return formatter.format(java.util.Date())
    }
}
