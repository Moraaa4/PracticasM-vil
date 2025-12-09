package com.example.clashcards

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.clashcards.data.local.AppDatabase
import com.example.clashcards.data.remote.ClashRoyaleApiClient
import com.example.clashcards.data.repository.CardRepositoryImpl
import com.example.clashcards.ui.navigation.AppNavHost

class MainActivity : ComponentActivity() {
    
    companion object {
        private const val API_TOKEN = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzUxMiIsImtpZCI6IjI4YTMxOGY3LTAwMDAtYTFlYi03ZmExLTJjNzQzM2M2Y2NhNSJ9.eyJpc3MiOiJzdXBlcmNlbGwiLCJhdWQiOiJzdXBlcmNlbGw6Z2FtZWFwaSIsImp0aSI6ImNiMmUzMDFlLTFjZDYtNGI1MC04OGUxLTM1MTBlMTQ4MTg2ZCIsImlhdCI6MTc2NTMyMTYzOSwic3ViIjoiZGV2ZWxvcGVyL2ZkNjRiOGM2LWNjNDMtOWYzOC05ZWJkLWIwYTM4YmExMGZlNCIsInNjb3BlcyI6WyJyb3lhbGUiXSwibGltaXRzIjpbeyJ0aWVyIjoiZGV2ZWxvcGVyL3NpbHZlciIsInR5cGUiOiJ0aHJvdHRsaW5nIn0seyJjaWRycyI6WyIxODcuMjQ0LjExNC4xNDgiXSwidHlwZSI6ImNsaWVudCJ9XX0.yiRVLDmST6fj_kT_VgL1w8Vp90SJVhH0gHTNDCpBsmSyakjrmP9RJZMkqez545-GS2vGEe3aGNpc4kGxHWaRkQ"
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "clash_cards_db"
        ).fallbackToDestructiveMigration()
        .build()
        
        val apiService = ClashRoyaleApiClient.create(API_TOKEN)
        
        val repository = CardRepositoryImpl(
            api = apiService,
            dao = database.favoriteCardDao()
        )
        
        val darkColorScheme = darkColorScheme(
            primary = Color(0xFF5C6BC0),
            onPrimary = Color.White,
            primaryContainer = Color(0xFF3949AB),
            onPrimaryContainer = Color.White,
            secondary = Color(0xFFFFD700),
            onSecondary = Color.Black,
            background = Color(0xFF1A237E),
            onBackground = Color.White,
            surface = Color(0xFF283593),
            onSurface = Color.White,
            error = Color(0xFFE91E63),
            onError = Color.White
        )
        
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    AppNavHost(
                        navController = navController,
                        repository = repository
                    )
                }
            }
        }
    }
}
