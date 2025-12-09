package com.example.scores.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.scores.viewmodel.StudentViewModel

@Composable
fun StatisticsScreen(viewModel: StudentViewModel) {
    var statScreen by remember { mutableStateOf(0) }
    val screens = listOf("Promedio por grupo", "Mayor rezago", "Top 3 por grupo")

    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 14.dp)
    ) {
        screens.forEachIndexed { idx, label ->
            Button(
                onClick = { statScreen = idx },
                modifier = Modifier.weight(1f).padding(horizontal = 2.dp)
            ) {
                Text(label)
            }
        }
    }

    when (statScreen) {
        0 -> AverageByGroup(viewModel)
        1 -> LowestScoreByGroup(viewModel)
        2 -> TopThreeByGroup(viewModel)
    }
}
