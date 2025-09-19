package com.example.socialmedia.ui.component

import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import com.example.socialmedia.ui.utils.NavigationItems

@Composable
fun BottomBarView(navController: NavHostController) {
    val menu = listOf(
        NavigationItems.Home,
        NavigationItems.Search,
        NavigationItems.Add,
        NavigationItems.Activities,
        NavigationItems.Profile
    )

    var selectedRoute by remember { mutableStateOf("home") }

    BottomAppBar {
        menu.forEach {
            NavigationBarItem(
                selected = selectedRoute == it.route,
                onClick = {
                    selectedRoute = it.route//when we change the selectedRoute just the item bar chang not the own screen
                    navController.navigate(it.route) {//for changing screen we use navController and change it with .navigate(give new route)
                        navController.graph.startDestinationRoute?.let { route ->
                            popUpTo(route) {
                                saveState = true
                            }
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        painter = painterResource(id = it.icon),
                        contentDescription = it.title
                    )
                })
        }
    }
}