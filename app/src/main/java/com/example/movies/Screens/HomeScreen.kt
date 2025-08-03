package com.example.movies.Screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.Upcoming
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.movies.Utils.MovieListUiEvent
import com.example.movies.Utils.Screen
import com.example.movies.ViewModel.MoviesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen( navController: NavHostController ){

    val movieListViewModel = hiltViewModel<MoviesViewModel>()
    val movieListState = movieListViewModel.movieListState.collectAsState().value
    val bottomNavController = rememberNavController()

    Scaffold(
        bottomBar = {
            bottomNavigationBar(bottomNavController = bottomNavController , moviesViewModel = movieListViewModel )
        },
        topBar = {
            TopAppBar(title = {
                Text(text = if(movieListState.isPopularScreen){
                    "Popular"
                }else{
                    "Upcoming"
                })
            })
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            NavHost(
                navController = bottomNavController,
                startDestination = Screen.Popular.route
            ) {
                composable(Screen.Popular.route) {
                    PopularScreen(
                        movieListState = movieListState,
                        navController = navController,
                        onEvent = movieListViewModel::onEvent
                    )
                }
                composable(Screen.Upcoming.route) {
                    UpcomingScreen(
                        movieListState = movieListState,
                        navController = navController,
                        onEvent = movieListViewModel::onEvent
                    )
                }
            }

        }
    }

}
@Composable
fun bottomNavigationBar(bottomNavController: NavController , moviesViewModel: MoviesViewModel) {

    val items = listOf(
        BottomItem(
            title = "Popular",
            icon = Icons.Rounded.Movie
        ),
        BottomItem(
            title = "Upcoming",
            icon = Icons.Rounded.Upcoming
        )
    )

    val selected = rememberSaveable {
        mutableIntStateOf(0)
    }

    NavigationBar {
        Row {
            items.forEachIndexed { index, bottomItem ->
                NavigationBarItem(
                    selected = selected.intValue == index,
                    onClick = {
                        if( selected.intValue != index ) {
                            selected.intValue = index
                            when (selected.intValue) {
                                0 -> {
                                    moviesViewModel.onEvent(MovieListUiEvent.Navigate)
                                    bottomNavController.popBackStack()
                                    bottomNavController.navigate(Screen.Popular.route)
                                }

                                1 -> {
                                    moviesViewModel.onEvent(MovieListUiEvent.Navigate)
                                    bottomNavController.popBackStack()
                                    bottomNavController.navigate(Screen.Upcoming.route)
                                }
                            }
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = bottomItem.icon,
                            contentDescription = bottomItem.title,
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }, label = {
                        Text(
                            text = bottomItem.title,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                )
            }
        }
    }
}

data class BottomItem(
    val title: String,
    val icon: ImageVector
)