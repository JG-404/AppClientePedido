package com.example.appclientepedido.view

import android.R.attr.contentDescription
import android.R.attr.tint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.appclientepedido.viewmodel.ClienteViewModel

@Composable
fun GerenciarClientes(navController: NavController, viewModel: ClienteViewModel = viewModel()){
    val isLoading by viewModel.isLoading.collectAsState()
    val clientes by viewModel.clientes.collectAsState()

    Column(
        modifier = Modifier.padding(15.dp)
    ) {

        Spacer(modifier = Modifier.height(15.dp))

        IconButton(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Voltar",
                modifier = Modifier.size(40.dp)
            )
        }


        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(clientes) { clientes ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(15.dp).fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column() {
                                Text(text = clientes.idCliente, fontSize = 15.sp)

                                Text(text = clientes.nome, fontSize = 15.sp)
                                Text(text = clientes.telefone, fontSize = 15.sp)
                            }

                            Row(){
                                IconButton(
                                    onClick = {
                                        navController.navigate("atualizar/${clientes.idCliente}")
                                    }
                                ) {
                                    Icon(
                                        Icons.Default.Edit,
                                        contentDescription = "Atualizar Cliente",
                                        tint = Color.Yellow
                                    )
                                }

                                IconButton(
                                    onClick = {
                                        viewModel.excluirCliente(clientes.idCliente.toInt())
                                    }
                                ) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Excluir Cliente",
                                        tint = Color.Red
                                    )
                                }
                            }

                        }
                    }
                }
            }
        }
    }
}