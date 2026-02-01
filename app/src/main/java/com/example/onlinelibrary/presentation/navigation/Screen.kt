package com.example.onlinelibrary.presentation.navigation

sealed class Screen(val route: String) {
    object Library : Screen("library_screen")
    object Events : Screen("events_screen")
    object Booking : Screen("booking_screen")
    object Services : Screen("services_screen")
    object Profile : Screen("profile_screen")
}