package com.example.onlinelibrary.presentation.navigation

sealed class Screen(val route: String) {
    object Library : Screen("library_screen")      // Главная: Что почитать, Жанры, Популярное
    object Events : Screen("events_screen")        // Афиша мероприятий
    object Booking : Screen("booking_screen")      // Мои бронирования и аренды
    object Services : Screen("services_screen")    // Платные услуги и сервисы
    object Profile : Screen("profile_screen")      // Личный кабинет
}