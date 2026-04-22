package com.example.a211590_hadif_drnazatul_lab4.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun InputScreen(navController: NavController, viewModel: Lab4ViewModel) {
    var titleInput by remember { mutableStateOf("") }
    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(16.dp)) {
        Text("ThesiSmart", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Card(shape = RoundedCornerShape(20.dp), elevation = CardDefaults.cardElevation(6.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Enter Thesis Title")
                OutlinedTextField(value = titleInput, onValueChange = { titleInput = it }, modifier = Modifier.fillMaxWidth())
                Button(onClick = {
                    viewModel.generateData(titleInput)
                    navController.navigate("preview")
                }, modifier = Modifier.fillMaxWidth()) { Text("Generate Thesis") }
            }
        }
    }
}

@Composable
fun PreviewScreen(navController: NavController, viewModel: Lab4ViewModel) {
    val data by viewModel.data.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Preview", style = MaterialTheme.typography.headlineMedium)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Generated Thesis", style = MaterialTheme.typography.titleMedium)
                Text(if (data.content.length > 100) data.content.take(100) + "..." else data.content)
            }
        }
        Button(onClick = { navController.navigate("details") }) { Text("View Details") }
        OutlinedButton(onClick = { navController.popBackStack() }) { Text("Back") }
    }
}

@Composable
fun DetailsScreen(navController: NavController, viewModel: Lab4ViewModel) {
    val data by viewModel.data.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Details", style = MaterialTheme.typography.headlineMedium)
        Text(data.content)
        Button(onClick = { navController.popBackStack() }) { Text("Back") }
    }
}