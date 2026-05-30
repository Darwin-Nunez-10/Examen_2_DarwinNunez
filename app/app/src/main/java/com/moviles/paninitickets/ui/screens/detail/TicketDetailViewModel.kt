package com.moviles.paninitickets.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.moviles.paninitickets.data.repository.TicketRepository
import com.moviles.paninitickets.domain.model.Priority
import com.moviles.paninitickets.domain.model.TicketStatus
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class TicketDetailViewModel(
    private val ticketId: String,
    private val ticketRepository: TicketRepository
) : ViewModel() {

    val uiState: StateFlow<TicketDetailUiState> = ticketRepository.tickets
        .map { tickets ->
            TicketDetailUiState(
                isLoading = false,
                ticket = tickets.firstOrNull { it.id == ticketId }
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = TicketDetailUiState(isLoading = true)
        )

    fun changeStatus(status: TicketStatus) = ticketRepository.updateStatus(ticketId, status)

    fun changePriority(priority: Priority) = ticketRepository.updatePriority(ticketId, priority)
}

class TicketDetailViewModelFactory(
    private val ticketId: String,
    private val ticketRepository: TicketRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        TicketDetailViewModel(
            ticketId = ticketId,
            ticketRepository = ticketRepository
        ) as T
}
