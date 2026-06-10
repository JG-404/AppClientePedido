package com.example.appclientepedido.view

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.appclientepedido.viewmodel.ClienteViewModel

@Composable
fun ProcurandoClienteScreen(navController: NavController, viewModel: ClienteViewModel = viewModel()){
    var idInput by remember { mutableStateOf("") }
    val cliente by viewModel.clienteEncontrado.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("Procurar Cliente")

        Spacer(modifier = Modifier.padding(15.dp))

        OutlinedTextField(
            value = idInput,
            onValueChange = {idInput = it},
            label = {Text("Id do cliente")},
            modifier = Modifier.width(300.dp)
        )

        val context = LocalContext.current

        var pesquisou by remember { mutableStateOf(false) }

        Spacer(modifier = Modifier.padding(15.dp))

        if (cliente != null) {
            Card (
                modifier = Modifier.width(250.dp).padding(vertical = 8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column (modifier = Modifier.padding(15.dp)) {
                    Text(cliente!!.idCliente)
                    Text(cliente!!.nome)
                    Text(cliente!!.telefone)
                }
            }
        }
        else if(pesquisou){
            Text("Cliente não encontrado")
        }

        Spacer(modifier = Modifier.padding(15.dp))

        Button(
            onClick = {
                if (idInput.isNotBlank()){
                    try {
                        viewModel.procurarCliente(idInput.toInt())
                    }
                    catch (e : Exception){
                        Toast.makeText(
                            context,
                            "Preencha o campo apenas com numeros",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        ) {
            Text("Buscar")
        }

        Spacer(modifier = Modifier.padding(10.dp))

        Button(
            onClick = { navController.popBackStack() }
        ) {
            Text("Voltar")
        }
    }
}