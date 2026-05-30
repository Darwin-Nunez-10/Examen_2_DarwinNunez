package com.moviles.paninitickets.data.remote.dto

data class CreateTicketRequest(
    val title: String,
    val description: String,
    val priority: String,
    val provider: String,
    val category: String
)
