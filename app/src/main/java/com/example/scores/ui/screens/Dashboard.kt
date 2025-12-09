package com.example.scores.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.scores.viewmodel.StudentViewModel

@Composable
fun Dashboard(viewModel: StudentViewModel) {
    val students = viewModel.students
    Column(Modifier.padding(16.dp)) {
        Text("Lista de estudiantes", style = MaterialTheme.typography.titleLarge)
        LazyColumn {
            items(students) { student ->
                Card(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(Modifier.padding(8.dp)) {
                        Text("${student.name} ${student.lastName} (${student.grade}, Grupo ${student.group})")
                        Text("Score: ${student.score}")
                        Row {
                            Button(
                                onClick = { viewModel.removeStudent(student.id) },
                                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error)
                            ) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}
