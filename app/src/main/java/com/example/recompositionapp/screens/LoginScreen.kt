package com.example.recompositionapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.recompositionapp.uiState.LoginUiState
import com.example.recompositionapp.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    navController: NavHostController,
    loginViewModel: LoginViewModel = viewModel()
) {

    LaunchedEffect(loginViewModel.loginCorrecto) {

        if (loginViewModel.loginCorrecto) {

            navController.navigate("home") {

                popUpTo("login") {
                    inclusive = true
                }

            }

        }

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Iniciar Sesión",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = loginViewModel.email,
            onValueChange = {
                loginViewModel.email = it
            },
            label = {
                Text("Correo")
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = loginViewModel.password,
            onValueChange = {
                loginViewModel.password = it
            },
            label = {
                Text("Contraseña")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                loginViewModel.login()

            }
        ) {
            Text("Ingresar")
        }

        Spacer(modifier = Modifier.height(12.dp))

        when (val state = loginViewModel.uiState) {

            LoginUiState.Idle -> {}

            LoginUiState.Success -> {
                Text("Inicio de sesión correcto")
            }

            is LoginUiState.Error -> {
                Text(state.message)
            }
        }

        TextButton(
            onClick = {
                navController.navigate("register")
            }
        ) {
            Text("¿No tienes cuenta? Regístrate")
        }

    }
}