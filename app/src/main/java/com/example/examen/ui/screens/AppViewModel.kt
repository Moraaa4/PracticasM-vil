package com.example.examen.ui.screens

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen.data.AppDatabase
import com.example.examen.data.ThemeDataStore
import com.example.examen.data.UserEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val userDao = AppDatabase.getDatabase(application).userDao()
    private val themeDataStore = ThemeDataStore(application)


    fun saveUserData(name: String, email: String, phone: String, address: String) {
        viewModelScope.launch {
            val user = UserEntity(
                name = name,
                email = email,
                phone = phone,
                address = address
            )
            userDao.insertUser(user)
        }
    }

    val darkThemeEnabled: StateFlow<Boolean> = themeDataStore.isDarkTheme.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = false
    )

    fun setThemePreference(isDark: Boolean) {
        viewModelScope.launch {
            themeDataStore.saveThemePreference(isDark)
        }
    }
}