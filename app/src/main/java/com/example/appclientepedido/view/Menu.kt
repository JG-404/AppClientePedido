package com.example.appclientepedido.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun menu(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {
                navController.navigate("listar")
            }
        ) { Text("Ver Clientes") }
        Button(
            onClick = {
                navController.navigate("procurar")
            }
        ) { Text("Procurar Cliente") }
        Button(
            onClick = {
                navController.navigate("adicionar")
            }
        ) { Text("Adicionar Cliente") }
        Button(
            onClick = {
                navController.navigate("gerenciar")
            }
        ) { Text("Gerenciar Clientes") }
    }
}