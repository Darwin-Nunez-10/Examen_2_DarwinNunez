package com.moviles.paninitickets

import androidx.compose.runtime.Composable
import com.moviles.paninitickets.navigation.AppNavHost
import com.moviles.paninitickets.ui.theme.PaniniTicketsTheme

@Composable
fun PaniniTicketsApp() {
    PaniniTicketsTheme {
        AppNavHost()
    }
}
