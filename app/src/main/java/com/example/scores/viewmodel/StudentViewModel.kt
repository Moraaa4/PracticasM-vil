package com.example.scores.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.scores.model.Student

class StudentViewModel : ViewModel() {
    val students = mutableStateListOf<Student>()

    fun addStudent(student: Student) {
        students.add(student)
    }

    fun updateStudent(updatedStudent: Student) {
        val index = students.indexOfFirst { it.id == updatedStudent.id }
        if (index != -1) {
            students[index] = updatedStudent
        }
    }

    fun removeStudent(studentId: Int) {
        students.removeAll { it.id == studentId }
    }

    fun getAverageByGroup(): Map<String, Double> {
        return students.groupBy { it.group }
            .mapValues { (_, groupStudents) ->
                if (groupStudents.isNotEmpty())
                    groupStudents.map { it.score }.average()
                else
                    0.0
            }
    }

    fun getLowestScoreByGroup(): Map<String, Student?> {
        return students.groupBy { it.group }
            .mapValues { (_, groupStudents) ->
                groupStudents.minByOrNull { it.score }
            }
    }

    fun getTopThreeByGroup(): Map<String, List<Student>> {
        return students.groupBy { it.group }
            .mapValues { (_, groupStudents) ->
                groupStudents.sortedByDescending { it.score }
                    .take(3)
            }
    }
}
