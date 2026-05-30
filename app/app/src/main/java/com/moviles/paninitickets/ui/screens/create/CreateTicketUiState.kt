package com.moviles.paninitickets.ui.screens.create

data class CreateTicketUiState(
    val isSaving: Boolean = false,
    val created: Boolean = false,
    val errorMessage: String? = null
)
