package com.example.nature.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.nature.ui.screens.NavigationRoutes

enum class BottomNavItem(val label: String, val icon: ImageVector, val route: String) {
    HOME("Home", Icons.Filled.Home, NavigationRoutes.HOME.name),
    SEARCH("Search", Icons.Filled.Search, NavigationRoutes.SEARCH.name),
    FAVORITES("Favorites", Icons.Filled.BookmarkBorder, NavigationRoutes.FAVOURITES.name)
}

@Composable
fun BottomBar(
    currentRoute: String?,
    onTabSelected: (BottomNavItem) -> Unit
) {

    NavigationBar {
        BottomNavItem.entries.forEach { item ->
            val selected = currentRoute == item.route
            NavigationBarItem(
                selected = selected,
                onClick = { if (!selected)onTabSelected(item) },
                icon = { Icon(item.icon, contentDescription = item.label) },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.secondary,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurface,
                    disabledIconColor = MaterialTheme.colorScheme.onSecondary,
                    disabledTextColor = MaterialTheme.colorScheme.tertiary,
                    selectedTextColor = MaterialTheme.colorScheme.onSurface,
                )
            )
        }
    }
}
