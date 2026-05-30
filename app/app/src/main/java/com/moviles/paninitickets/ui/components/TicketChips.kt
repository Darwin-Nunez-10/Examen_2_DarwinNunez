package com.moviles.paninitickets.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moviles.paninitickets.domain.model.Priority
import com.moviles.paninitickets.domain.model.TicketStatus
import com.moviles.paninitickets.ui.theme.AppBlack
import com.moviles.paninitickets.ui.theme.AppBlue
import com.moviles.paninitickets.ui.theme.AppSecondaryText

@Composable
fun LabelChip(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        color = color,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.sp,
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.10f))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

@Composable
fun PriorityChip(priority: Priority, modifier: Modifier = Modifier) {
    LabelChip(text = priority.label, color = priorityColor(priority), modifier = modifier)
}

@Composable
fun StatusChip(status: TicketStatus, modifier: Modifier = Modifier) {
    LabelChip(text = status.label, color = statusColor(status), modifier = modifier)
}

fun priorityColor(priority: Priority): Color = when (priority) {
    Priority.ALTA -> AppBlue
    Priority.MEDIA -> AppBlack
    Priority.BAJA -> AppSecondaryText
}

fun statusColor(status: TicketStatus): Color = when (status) {
    TicketStatus.ABIERTO -> AppBlue
    TicketStatus.EN_PROGRESO -> AppBlack
    TicketStatus.RESUELTO -> AppSecondaryText
    TicketStatus.CERRADO -> AppSecondaryText
}
