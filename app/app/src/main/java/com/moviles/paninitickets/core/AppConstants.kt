package com.moviles.paninitickets.core

object AppConstants {

    object Api {

        const val BASE_URL = "https://api.panini-tickets.example/"

        object Paths {
            const val TICKETS = "api/tickets"
            const val TICKET_BY_ID = "api/tickets/{id}"
            const val TICKET_STATUS = "api/tickets/{id}/status"
            const val TICKET_PRIORITY = "api/tickets/{id}/priority"
        }
    }
}
