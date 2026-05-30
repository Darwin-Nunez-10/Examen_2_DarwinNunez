package com.moviles.paninitickets.di

import com.moviles.paninitickets.data.repository.TicketRepository

object AppContainer {

    val ticketRepository: TicketRepository by lazy {
        TicketRepository()
    }
}
