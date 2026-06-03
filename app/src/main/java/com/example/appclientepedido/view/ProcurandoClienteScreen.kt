package com.example.appclientepedido.view

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun ProcurandoClienteScreen(navController: NavController){
    Button(
        onClick = {navController.popBackStack()}
    ) {
        Text("Voltar")
    }
}