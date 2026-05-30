package com.moviles.paninitickets.ui.screens.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.moviles.paninitickets.core.FeatureFlags
import com.moviles.paninitickets.core.UserMessages
import com.moviles.paninitickets.di.AppContainer
import com.moviles.paninitickets.domain.model.Priority
import com.moviles.paninitickets.domain.model.Ticket
import com.moviles.paninitickets.domain.model.TicketStatus
import com.moviles.paninitickets.ui.components.DropdownField
import com.moviles.paninitickets.ui.components.PriorityChip
import com.moviles.paninitickets.ui.components.StatusChip
import com.moviles.paninitickets.ui.theme.AppSecondaryText

@Composable
fun TicketDetailScreen(
    ticketId: String,
    modifier: Modifier = Modifier,
    viewModel: TicketDetailViewModel = viewModel(
        factory = TicketDetailViewModelFactory(ticketId, AppContainer.ticketRepository)
    )
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val ticket = uiState.ticket

    Box(modifier = modifier.fillMaxSize()) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            ticket == null -> {
                Text(
                    text = UserMessages.Tickets.LOAD_ERROR,
                    color = AppSecondaryText,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            else -> {
                DetailContent(
                    ticket = ticket,
                    onStatusChange = viewModel::changeStatus,
                    onPriorityChange = viewModel::changePriority
                )
            }
        }
    }
}

@Composable
private fun DetailContent(
    ticket: Ticket,
    onStatusChange: (TicketStatus) -> Unit,
    onPriorityChange: (Priority) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = ticket.title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PriorityChip(priority = ticket.priority)
            StatusChip(status = ticket.status)
        }

        Spacer(modifier = Modifier.height(20.dp))

        InfoRow(UserMessages.Tickets.PROVIDER_LABEL, ticket.provider)
        InfoRow(UserMessages.Tickets.CATEGORY_LABEL, ticket.category.label)
        InfoRow(UserMessages.Tickets.CREATED_AT_LABEL, ticket.createdAt)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = UserMessages.Tickets.DESCRIPTION_LABEL,
            style = MaterialTheme.typography.labelLarge,
            color = AppSecondaryText
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = ticket.description,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = UserMessages.Detail.CHANGE_STATUS,
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        DropdownField(
            label = UserMessages.Tickets.STATUS_LABEL,
            selected = ticket.status,
            options = TicketStatus.entries,
            optionLabel = { it.label },
            onSelected = onStatusChange
        )

        if (FeatureFlags.ENABLE_PRIORITY_UPDATE) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = UserMessages.Detail.CHANGE_PRIORITY,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            DropdownField(
                label = UserMessages.Tickets.PRIORITY_LABEL,
                selected = ticket.priority,
                options = Priority.entries,
                optionLabel = { it.label },
                onSelected = onPriorityChange
            )
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = AppSecondaryText
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
