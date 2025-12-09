package com.example.scores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scores.ui.screens.MainScreen
import com.example.scores.viewmodel.StudentViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val studentViewModel: StudentViewModel = viewModel()
            MainScreen(studentViewModel)
        }
    }
}
