package com.example.scores.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.scores.model.Student
import com.example.scores.viewmodel.StudentViewModel

@Composable
fun EditStudent(viewModel: StudentViewModel) {
    var editId by remember { mutableStateOf<Int?>(null) }
    var name by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("") }
    var group by remember { mutableStateOf("") }
    var score by remember { mutableStateOf("") }

    val students = viewModel.students

    Column(Modifier.padding(16.dp)) {
        Text("Selecciona un estudiante para editar:", style = MaterialTheme.typography.titleMedium)
        LazyColumn {
            items(students) { student ->
                Button(onClick = {
                    editId = student.id
                    name = student.name
                    lastName = student.lastName
                    grade = student.grade
                    group = student.group
                    score = student.score.toString()
                }, Modifier.padding(vertical = 2.dp)) {
                    Text("${student.name} ${student.lastName}")
                }
            }
        }

        if (editId != null) {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") })
            OutlinedTextField(value = lastName, onValueChange = { lastName = it }, label = { Text("Apellido") })
            OutlinedTextField(value = grade, onValueChange = { grade = it }, label = { Text("Grado") })
            OutlinedTextField(value = group, onValueChange = { group = it }, label = { Text("Grupo") })
            OutlinedTextField(value = score, onValueChange = { score = it }, label = { Text("Score") })
            Button(onClick = {
                val scoreVal = score.toDoubleOrNull() ?: 0.0
                viewModel.updateStudent(Student(editId!!, name, lastName, grade, group, scoreVal))
                editId = null; name = ""; lastName = ""; grade = ""; group = ""; score = ""
            }, Modifier.padding(top = 10.dp)) {
                Text("Guardar cambios")
            }
        }
    }
}
