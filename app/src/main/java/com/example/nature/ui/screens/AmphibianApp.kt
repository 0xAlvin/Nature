package com.example.nature.ui.screens

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController


@Composable
fun AmphibianApp(){
    val amphibiansViewModel : AmphibianViewModel = viewModel(factory = AmphibianViewModel.Factory)
    val navController = rememberNavController()

    AmphibiansNavHost(
        navController = navController,
        amphibiansViewModel = amphibiansViewModel
    )
}
