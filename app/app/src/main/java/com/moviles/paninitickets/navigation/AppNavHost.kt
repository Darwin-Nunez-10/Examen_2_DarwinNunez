package com.moviles.paninitickets.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.moviles.paninitickets.core.FeatureFlags
import com.moviles.paninitickets.core.UserMessages
import com.moviles.paninitickets.ui.screens.create.CreateTicketScreen
import com.moviles.paninitickets.ui.screens.detail.TicketDetailScreen
import com.moviles.paninitickets.ui.screens.list.TicketListScreen
import com.moviles.paninitickets.ui.screens.login.LoginScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppDestinations.LOGIN,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(route = AppDestinations.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(AppDestinations.TICKET_LIST) {
                        popUpTo(AppDestinations.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(route = AppDestinations.TICKET_LIST) {
            Scaffold(
                topBar = { TopAppBar(title = { Text(UserMessages.Tickets.LIST_TITLE) }) },
                floatingActionButton = {
                    if (FeatureFlags.ENABLE_CREATE_TICKET) {
                        FloatingActionButton(
                            onClick = { navController.navigate(AppDestinations.TICKET_CREATE) }
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = UserMessages.Tickets.CREATE_TITLE)
                        }
                    }
                }
            ) { padding ->
                TicketListScreen(
                    onTicketClick = { id ->
                        navController.navigate(AppDestinations.ticketDetailRoute(id))
                    },
                    modifier = Modifier.padding(padding)
                )
            }
        }

        composable(
            route = "${AppDestinations.TICKET_DETAIL}/{${AppDestinations.TICKET_ID_ARG}}",
            arguments = listOf(navArgument(AppDestinations.TICKET_ID_ARG) { type = NavType.StringType })
        ) { backStackEntry ->
            val ticketId = backStackEntry.arguments
                ?.getString(AppDestinations.TICKET_ID_ARG)
                .orEmpty()

            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(UserMessages.Tickets.DETAIL_TITLE) },
                        navigationIcon = { BackButton { navController.popBackStack() } }
                    )
                }
            ) { padding ->
                TicketDetailScreen(
                    ticketId = ticketId,
                    modifier = Modifier.padding(padding)
                )
            }
        }

        composable(route = AppDestinations.TICKET_CREATE) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(UserMessages.Tickets.CREATE_TITLE) },
                        navigationIcon = { BackButton { navController.popBackStack() } }
                    )
                }
            ) { padding ->
                CreateTicketScreen(
                    onTicketCreated = { navController.popBackStack() },
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}

@Composable
private fun BackButton(onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Volver"
        )
    }
}
