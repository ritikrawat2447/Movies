package com.example.movies.Utils.States

import com.example.movies.Model.Movie

data class DetailsState(
    val isLoading : Boolean = false ,
    val movie : Movie?= null
)