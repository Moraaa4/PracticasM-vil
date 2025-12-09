package com.example.scores.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import com.example.scores.viewmodel.StudentViewModel

@Composable
fun MainScreen(viewModel: StudentViewModel) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabTitles = listOf("Gestión", "Estadísticas")

    Column {
        TabRow(selectedTabIndex = selectedTab) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        when(selectedTab) {
            0 -> ManagementScreen(viewModel)
            1 -> StatisticsScreen(viewModel)
        }
    }
}
