package com.koltfisher.onsitetoolkit.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.koltfisher.onsitetoolkit.ui.navigation.AppScreen
import com.koltfisher.onsitetoolkit.ui.screens.CalculatorScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnSiteToolkitApp() {
    var currentScreen by remember { mutableStateOf(AppScreen.Calculator) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("OnSite Toolkit") }
            )
        },
        bottomBar = {
            NavigationBar {
                AppScreen.entries.forEach { screen ->
                    NavigationBarItem(
                        selected = currentScreen == screen,
                        onClick = { currentScreen = screen },
                        icon = {},
                        label = { Text(screen.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {
                AppScreen.Calculator -> CalculatorScreen()

                AppScreen.Ports -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Ports screen coming next")
                }

                AppScreen.Checklists -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Checklists screen coming next")
                }
            }
        }
    }
}