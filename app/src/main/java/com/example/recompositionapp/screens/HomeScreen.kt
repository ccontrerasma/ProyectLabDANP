package com.example.recompositionapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.recompositionapp.components.AppBottomBar
import com.example.recompositionapp.components.AppTopBar
import com.example.recompositionapp.components.PrimaryButton
import com.example.recompositionapp.components.ProductList
import com.example.recompositionapp.components.SearchBar
import com.example.recompositionapp.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    navController: NavHostController,
    homeViewModel: HomeViewModel = viewModel()
) {

    Scaffold(

        topBar = {
            AppTopBar()
        },

        bottomBar = {
            AppBottomBar(navController)
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(12.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                SearchBar(
                    value = homeViewModel.searchText,
                    onValueChange = {
                        homeViewModel.onSearchChange(it)
                    },
                    modifier = Modifier.weight(1f)
                )

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                PrimaryButton(
                    text = "Buscar"
                ) {

                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Text(
                text = "Productos Destacados",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            if (homeViewModel.isLoading) {

                CircularProgressIndicator()

            } else {

                ProductList(
                    productos = homeViewModel.products
                )
            }


        }
    }
}