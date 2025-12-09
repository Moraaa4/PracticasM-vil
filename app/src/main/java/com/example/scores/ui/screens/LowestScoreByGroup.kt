package com.example.scores.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.scores.viewmodel.StudentViewModel

@Composable
fun LowestScoreByGroup(viewModel: StudentViewModel) {
    val lowestByGroup = viewModel.getLowestScoreByGroup()
    Column(Modifier.padding(16.dp)) {
        Text("Alumno con mayor rezago (menor promedio) por grupo", style = MaterialTheme.typography.titleLarge)
        lowestByGroup.forEach { (group, student) ->
            if (student != null) {
                Text(
                    "Grupo $group: ${student.name} ${student.lastName} - Score: ${student.score}"
                )
            } else {
                Text("Grupo $group: Sin alumnos")
            }
        }
    }
}
