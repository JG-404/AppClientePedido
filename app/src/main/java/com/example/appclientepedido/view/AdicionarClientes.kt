package com.example.appclientepedido.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.appclientepedido.viewmodel.ClienteViewModel

@Composable
fun AdicionarClientes(navController: NavController, viewModel: ClienteViewModel = viewModel()){
    var nomeInput by remember{ mutableStateOf("") }

    var telefoneInput by remember{ mutableStateOf("") }

    Column(
         modifier = Modifier.padding(15.dp)
    ) {
        Text("Gerenciamento de Clientes", fontSize = 20.sp)

        Spacer(modifier = Modifier.height(15.dp))

        //formulario apra incluir cliente

        OutlinedTextField(
            value = nomeInput,
            onValueChange = {nomeInput = it},
            label = {Text("Nome do Cliente")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = telefoneInput,
            onValueChange = {telefoneInput = it},
            label = {Text("Telefone")},
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = {
                if (nomeInput.isNotBlank() && telefoneInput.isNotBlank()){
                    viewModel.adicionarCliente(nome = nomeInput, telefone = telefoneInput, idCliente = "xd")
                }
            }
        ) {
            Text("Adicionar Cliente")
        }
        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = {navController.popBackStack()}
        ) {
            Text("Voltar")
        }
    }
}