package com.example.examen.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ThemeScreen(
    navController: NavController,
    currentDarkTheme: Boolean,
    onThemeChanged: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Cambiar Tema", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { onThemeChanged(true) },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Modo Oscuro")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onThemeChanged(false) },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Modo Claro")
        }
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Volver al Dashboard")
        }
    }
}