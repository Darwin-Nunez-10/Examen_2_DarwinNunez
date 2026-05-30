package com.moviles.paninitickets.navigation

import android.net.Uri

object AppDestinations {

    const val LOGIN = "login"
    const val TICKET_LIST = "ticketList"
    const val TICKET_DETAIL = "ticketDetail"
    const val TICKET_CREATE = "ticketCreate"

    const val TICKET_ID_ARG = "ticketId"

    fun ticketDetailRoute(ticketId: String): String =
        "$TICKET_DETAIL/${Uri.encode(ticketId)}"
}
