package com.example.scores.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.scores.viewmodel.StudentViewModel

@Composable
fun ManagementScreen(viewModel: StudentViewModel) {
    var currentScreen by remember { mutableStateOf(0) }
    val screens = listOf("Dashboard", "Editar", "Agregar")

    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 14.dp)
    ) {
        screens.forEachIndexed { idx, label ->
            Button(
                onClick = { currentScreen = idx },
                modifier = Modifier.weight(1f).padding(horizontal = 2.dp)
            ) {
                Text(label)
            }
        }
    }

    when (currentScreen) {
        0 -> Dashboard(viewModel)
        1 -> EditStudent(viewModel)
        2 -> AddStudent(viewModel)
    }
}
