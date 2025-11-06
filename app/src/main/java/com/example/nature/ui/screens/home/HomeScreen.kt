package com.example.nature.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.nature.data.model.Amphibian
import com.example.nature.ui.components.AnimalGrid
import com.example.nature.ui.screens.NavigationRoutes
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun HomeScreen(
    data: List<Amphibian>,
    navController: NavHostController,
) {

        AnimalGrid(
            data = data,
            onAnimalClick = { animalName ->
                val encodedName = URLEncoder.encode(animalName, StandardCharsets.UTF_8.toString())
                navController.navigate("${NavigationRoutes.DETAILS.name}/$encodedName")
            }
        )

}

