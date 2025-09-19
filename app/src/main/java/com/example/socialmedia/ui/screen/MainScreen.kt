package com.example.socialmedia.ui.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.socialmedia.ui.component.BottomBarView
import com.example.socialmedia.ui.component.TopAppView


@Composable
fun MainScreen() {
    val navController = rememberNavController()
    var fullScreen by remember { mutableStateOf(false) }
    Scaffold(
        topBar = { if (!fullScreen) TopAppView() },
        bottomBar = { if (!fullScreen) BottomBarView(navController) }
    ) {
        NavHost(
            modifier = Modifier.padding(it),
            startDestination = "home",
            navController = navController
        ) {
            composable("home") {
                HomeScreen(navController)
                fullScreen = false
            }
            composable("search") {
                SearchScreen()
                fullScreen = false
            }
            composable("add") {
                AddPostScreen()
                fullScreen = false
            }
            composable("activities") {
                ActivitiesScreen()
                fullScreen = false
            }
            composable("profile") {
                ProfileScreen()
                fullScreen = false
            }
            composable("showStory/{id}", arguments = listOf(navArgument("id") {
                type = NavType.IntType
            })) { entry ->
                fullScreen = true
                ShowStoryScreen(entry.arguments?.getInt("id") ?: 0)
            }
        }
    }
}