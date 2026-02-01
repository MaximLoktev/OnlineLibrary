package com.example.onlinelibrary.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Library.route
    ) {
        composable(Screen.Library.route) { Placeholder("Библиотека (Главная)") }
        composable(Screen.Events.route) { Placeholder("Афиша мероприятий") }
        composable(Screen.Booking.route) { Placeholder("Мои бронирования") }
        composable(Screen.Services.route) { Placeholder("Сервисы и услуги") }
        composable(Screen.Profile.route) { Placeholder("Профиль пользователя") }
    }
}

@Composable
fun Placeholder(name: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Экран: $name")
    }
}