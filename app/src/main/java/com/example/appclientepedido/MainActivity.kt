package com.example.appclientepedido

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appclientepedido.model.Cliente
import com.example.appclientepedido.service.ClienteScreen
import com.example.appclientepedido.ui.theme.AppClientePedidoTheme
import com.example.appclientepedido.view.AdicionarClientes
import com.example.appclientepedido.view.AtualizarCliente
import com.example.appclientepedido.view.GerenciarClientes
import com.example.appclientepedido.view.ProcurandoClienteScreen
import com.example.appclientepedido.view.menu

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppClientePedidoTheme {
                Surface() {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "menu"
    ) {

        composable ("menu") {
            menu(navController = navController)
        }

        composable ("clientes") {
            ClienteScreen(navController = navController)
        }

        composable ("procurar") {
            ProcurandoClienteScreen(navController)
        }

        composable ("adicionar") {
            AdicionarClientes(navController)
        }

        composable ("gerenciar") {
            GerenciarClientes(navController)
        }

        composable("atualizar/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")!!.toInt()

            AtualizarCliente(
                navController = navController,
                id = id
            )
        }
    }
}