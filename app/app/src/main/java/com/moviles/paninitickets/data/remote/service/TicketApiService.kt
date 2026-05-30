package com.moviles.paninitickets.data.remote.service

import com.moviles.paninitickets.core.AppConstants
import com.moviles.paninitickets.data.remote.dto.CreateTicketRequest
import com.moviles.paninitickets.data.remote.dto.TicketDto
import com.moviles.paninitickets.data.remote.dto.UpdatePriorityRequest
import com.moviles.paninitickets.data.remote.dto.UpdateStatusRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface TicketApiService {

    @GET(AppConstants.Api.Paths.TICKETS)
    suspend fun getTickets(): Response<List<TicketDto>>

    @GET(AppConstants.Api.Paths.TICKET_BY_ID)
    suspend fun getTicketById(@Path("id") id: String): Response<TicketDto>

    @POST(AppConstants.Api.Paths.TICKETS)
    suspend fun createTicket(@Body request: CreateTicketRequest): Response<TicketDto>

    @PATCH(AppConstants.Api.Paths.TICKET_STATUS)
    suspend fun updateStatus(
        @Path("id") id: String,
        @Body request: UpdateStatusRequest
    ): Response<TicketDto>

    @PATCH(AppConstants.Api.Paths.TICKET_PRIORITY)
    suspend fun updatePriority(
        @Path("id") id: String,
        @Body request: UpdatePriorityRequest
    ): Response<TicketDto>
}
