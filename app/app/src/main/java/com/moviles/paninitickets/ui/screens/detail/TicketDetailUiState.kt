package com.moviles.paninitickets.ui.screens.detail

import com.moviles.paninitickets.domain.model.Ticket

data class TicketDetailUiState(
    val isLoading: Boolean = true,
    val ticket: Ticket? = null
)
