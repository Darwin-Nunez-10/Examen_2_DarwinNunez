package com.moviles.paninitickets.ui.screens.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.moviles.paninitickets.core.UserMessages
import com.moviles.paninitickets.di.AppContainer
import com.moviles.paninitickets.ui.components.TicketCard
import com.moviles.paninitickets.ui.theme.AppError
import com.moviles.paninitickets.ui.theme.AppSecondaryText

@Composable
fun TicketListScreen(
    onTicketClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TicketListViewModel = viewModel(
        factory = TicketListViewModelFactory(AppContainer.ticketRepository)
    )
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(modifier = modifier.fillMaxSize()) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            uiState.errorMessage != null -> {
                Text(
                    text = uiState.errorMessage ?: UserMessages.Tickets.LOAD_ERROR,
                    color = AppError,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            uiState.tickets.isEmpty() -> {
                Text(
                    text = UserMessages.Tickets.EMPTY,
                    color = AppSecondaryText,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(items = uiState.tickets, key = { it.id }) { ticket ->
                        TicketCard(
                            ticket = ticket,
                            onClick = { onTicketClick(ticket.id) }
                        )
                    }
                }
            }
        }
    }
}
