package com.example.scores.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.scores.viewmodel.StudentViewModel

@Composable
fun TopThreeByGroup(viewModel: StudentViewModel) {
    val topThree = viewModel.getTopThreeByGroup()
    Column(Modifier.padding(16.dp)) {
        Text("Top 3 alumnos por grupo (mayor promedio)", style = MaterialTheme.typography.titleLarge)
        topThree.forEach { (group, students) ->
            Text("Grupo $group:")
            students.forEachIndexed { idx, student ->
                Text("  ${idx + 1}. ${student.name} ${student.lastName} - Score: ${student.score}")
            }
            if (students.isEmpty()) Text("  Sin alumnos")
        }
    }
}
