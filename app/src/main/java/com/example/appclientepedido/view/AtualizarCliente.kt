package com.example.appclientepedido.view

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.appclientepedido.viewmodel.ClienteViewModel

@Composable
fun AtualizarCliente(navController: NavController, viewModel: ClienteViewModel = viewModel(), id : Int) {
    var nomeInput by remember { mutableStateOf("") }

    var telefoneInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Gerenciamento de Clientes", fontSize = 20.sp)

        Spacer(modifier = Modifier.height(15.dp))

        //formulario apra incluir cliente

        OutlinedTextField(
            value = nomeInput,
            onValueChange = { nomeInput = it },
            label = { Text("Novo nome do Cliente") },
            modifier = Modifier.width(300.dp)
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = telefoneInput,
            onValueChange = { telefoneInput = it },
            label = { Text("Novo telefone") },
            modifier = Modifier.width(300.dp)
        )
        Spacer(modifier = Modifier.height(15.dp))

        val context = LocalContext.current

        Button(
            onClick = {
                if (nomeInput.isNotBlank() && telefoneInput.isNotBlank()) {
                    viewModel.atualizarCliente(
                        id = id,
                        nome = nomeInput,
                        telefone = telefoneInput,
                        idCliente = id.toString()
                    )
                    navController.popBackStack()
                }
                else{
                    Toast.makeText(
                        context,
                        "Preencha todos os campos",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        ) {
            Text("Atualizar Cliente")
        }
        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = { navController.popBackStack() }
        ) {
            Text("Voltar")
        }
    }
}