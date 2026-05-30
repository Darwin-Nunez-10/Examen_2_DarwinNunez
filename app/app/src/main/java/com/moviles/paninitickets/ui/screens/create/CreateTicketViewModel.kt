package com.moviles.paninitickets.ui.screens.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.moviles.paninitickets.core.UserMessages
import com.moviles.paninitickets.data.repository.TicketRepository
import com.moviles.paninitickets.domain.model.Priority
import com.moviles.paninitickets.domain.model.TicketCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CreateTicketViewModel(
    private val ticketRepository: TicketRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateTicketUiState())
    val uiState: StateFlow<CreateTicketUiState> = _uiState.asStateFlow()

    fun createTicket(
        title: String,
        description: String,
        provider: String,
        category: TicketCategory,
        priority: Priority
    ) {
        if (title.isBlank() || description.isBlank() || provider.isBlank()) {
            _uiState.value = _uiState.value.copy(errorMessage = UserMessages.Create.VALIDATION_ERROR)
            return
        }

        _uiState.value = _uiState.value.copy(isSaving = true, errorMessage = null)

        ticketRepository.addTicket(
            title = title.trim(),
            description = description.trim(),
            priority = priority,
            provider = provider.trim(),
            category = category
        )

        _uiState.value = _uiState.value.copy(isSaving = false, created = true)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

class CreateTicketViewModelFactory(
    private val ticketRepository: TicketRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        CreateTicketViewModel(ticketRepository = ticketRepository) as T
}
