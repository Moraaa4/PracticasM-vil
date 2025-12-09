package com.example.scores.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.scores.viewmodel.StudentViewModel

@Composable
fun AverageByGroup(viewModel: StudentViewModel) {
    val averages = viewModel.getAverageByGroup()
    Column(Modifier.padding(16.dp)) {
        Text("Promedio general por grupo", style = MaterialTheme.typography.titleLarge)
        averages.forEach { (group, avg) ->
            Text("Grupo $group: $avg")
        }
    }
}
