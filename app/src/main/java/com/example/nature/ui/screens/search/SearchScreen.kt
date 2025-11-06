package com.example.nature.ui.screens.search

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import com.example.nature.R
import com.example.nature.data.model.Amphibian
import com.example.nature.ui.components.AnimalGrid
import com.example.nature.ui.components.SearchBarWithAction
import com.example.nature.ui.screens.AmphibianViewModel
import com.example.nature.ui.screens.NavigationRoutes
import java.net.URLEncoder
import java.nio.charset.StandardCharsets


@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    amphibians: List<Amphibian>,
    amphibiansViewModel: AmphibianViewModel,
    navController: NavHostController
){
    var searchQuery by remember { mutableStateOf("") }

    val filteredAmphibians = if (searchQuery.isEmpty()) {
        amphibians
    } else {
        amphibians.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }

    Column(modifier = modifier) {
        SearchBarWithAction(
            hint = stringResource(R.string.search_hint),
            onSearchTriggered = { query ->
                searchQuery = query
            }
        )

        AnimalGrid(
            data = filteredAmphibians,
            onAnimalClick = { animalName ->
                val encodedName = URLEncoder.encode(animalName, StandardCharsets.UTF_8.toString())
                navController.navigate("${NavigationRoutes.DETAILS.name}/$encodedName")
            }
        )
    }
}