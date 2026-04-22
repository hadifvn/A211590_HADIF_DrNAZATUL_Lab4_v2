package com.example.a211590_hadif_drnazatul_lab4.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*

@Composable
fun AppNavigation(viewModel: Lab4ViewModel) {
    val navController = rememberNavController()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = { BottomNavBar() }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "input",
            modifier = Modifier.padding(padding)
        ) {
            composable("input") { InputScreen(navController, viewModel) }
            composable("preview") { PreviewScreen(navController, viewModel) }
            composable("details") { DetailsScreen(navController, viewModel) }
        }
    }
}

@Composable
fun BottomNavBar() {
    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
        NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
        NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.Edit, null) }, label = { Text("Write") })
        NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.Search, null) }, label = { Text("Insights") })
        NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Account") })
    }
}
