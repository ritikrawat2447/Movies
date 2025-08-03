package com.example.movies.Data.Local

import com.example.movies.Model.Movie
import com.example.movies.Utils.Resource
import kotlinx.coroutines.flow.Flow

interface MovieListRepository {
    suspend fun getMovieList(
        forceFetchFromRemote : Boolean,
        category : String ,
        page : Int
    ) : Flow<Resource<List<Movie>>>

    suspend fun getMovie(id : Int) : Flow<Resource<Movie>>
}