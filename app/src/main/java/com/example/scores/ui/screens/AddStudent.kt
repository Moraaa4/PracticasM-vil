package com.example.scores.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.scores.model.Student
import com.example.scores.viewmodel.StudentViewModel

@Composable
fun AddStudent(viewModel: StudentViewModel) {
    var name by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("") }
    var group by remember { mutableStateOf("") }
    var score by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Text("Agregar estudiante", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") })
        OutlinedTextField(value = lastName, onValueChange = { lastName = it }, label = { Text("Apellido") })
        OutlinedTextField(value = grade, onValueChange = { grade = it }, label = { Text("Grado") })
        OutlinedTextField(value = group, onValueChange = { group = it }, label = { Text("Grupo") })
        OutlinedTextField(value = score, onValueChange = { score = it }, label = { Text("Score") })
        Button(onClick = {
            val scoreVal = score.toDoubleOrNull() ?: 0.0
            if (name.isNotBlank() && lastName.isNotBlank() && grade.isNotBlank() && group.isNotBlank()) {
                val id = (viewModel.students.maxByOrNull { it.id }?.id ?: 0) + 1
                viewModel.addStudent(Student(id, name, lastName, grade, group, scoreVal))
                name = ""; lastName = ""; grade = ""; group = ""; score = ""
            }
        }, Modifier.padding(top = 10.dp)) {
            Text("Agregar")
        }
    }
}
