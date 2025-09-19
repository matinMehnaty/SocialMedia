package com.example.socialmedia.ui.utils

import com.example.socialmedia.R

open class NavigationItems(var route: String, var icon: Int, var title: String) {
    object Home: NavigationItems("home", R.drawable.baseline_home_24, "Home")
    object Search: NavigationItems("search", R.drawable.baseline_search_24, "Search")
    object Add: NavigationItems("add", R.drawable.baseline_add_circle_outline_24, "Add")
    object Activities: NavigationItems("activities", R.drawable.round_favorite_border_24, "Activities")
    object Profile: NavigationItems("profile", R.drawable.round_person_24, "Profile")
}