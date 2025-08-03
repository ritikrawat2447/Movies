package com.example.movies.Utils

sealed class Screen ( val route : String ) {
    object Home : Screen("home_screen")
    object Detail : Screen("detail_screen")
    object Popular : Screen("popular_screen")
    object Upcoming : Screen("upcoming_screen")
}