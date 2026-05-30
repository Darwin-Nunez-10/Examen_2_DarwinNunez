package com.moviles.paninitickets.ui.screens.list

import com.moviles.paninitickets.domain.model.Ticket

data class TicketListUiState(
    val isLoading: Boolean = true,
    val tickets: List<Ticket> = emptyList(),
    val errorMessage: String? = null
)
