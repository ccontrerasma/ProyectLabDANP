package com.example.recompositionapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recompositionapp.viewmodel.CheckoutViewModel

@Composable
fun CheckoutScreen(
    navController: NavHostController,
    checkoutViewModel: CheckoutViewModel = viewModel()
) {

    val producto = checkoutViewModel.product

    var compraRealizada by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Checkout",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = producto?.nombre ?: ""
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Total: S/. ${producto?.precio ?: 0.0}"
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = producto?.descripcion ?: ""
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                compraRealizada = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Confirmar Compra")
        }

        if (compraRealizada) {

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "✅ Compra realizada correctamente"
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    navController.navigate("home")
                }
            ) {
                Text("Volver al inicio")
            }
        }
    }
}