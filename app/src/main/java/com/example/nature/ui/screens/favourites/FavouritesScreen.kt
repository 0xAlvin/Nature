package com.example.nature.ui.screens.favourites

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.nature.data.model.Amphibian
import com.example.nature.ui.components.AnimalGrid
import com.example.nature.ui.screens.AmphibianViewModel
import com.example.nature.ui.screens.NavigationRoutes
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun FavouritesScreen(
    modifier: Modifier = Modifier,
    amphibians: List<Amphibian>,
    navController: NavHostController
){
    val favoriteAmphibians = amphibians.filter { it.isFavorite }

    Column(modifier = modifier) {
        AnimalGrid(
            data = favoriteAmphibians,
            onAnimalClick = { animalName ->
                val encodedName = URLEncoder.encode(animalName, StandardCharsets.UTF_8.toString())
                navController.navigate("${NavigationRoutes.DETAILS.name}/$encodedName")
            }
        )
    }
}
