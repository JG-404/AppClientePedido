package com.example.appclientepedido.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appclientepedido.model.Cliente
import com.example.appclientepedido.service.RetrofitAppApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import retrofit2.HttpException

class ClienteViewModel : ViewModel() {
    val api = RetrofitAppApi.apiService

    private val _clientes = MutableStateFlow<List<Cliente>>(emptyList())
    val clientes : StateFlow<List<Cliente>> = _clientes

    private val _isLoading = MutableStateFlow(false)
    val isLoading : StateFlow<Boolean> = _isLoading

    init{
        carregarCliente()
    }
    fun carregarCliente(){
        viewModelScope.launch {
            try{
                _clientes.value = api.getClientes()
            }
            catch (e : Exception){
                e.printStackTrace()
            }
            finally {
                _isLoading.value = false
            }
        }
    }

    fun adicionarCliente(nome: String, telefone:String, idCliente: String){
        viewModelScope.launch {
            try{
                val novoCliente = Cliente(idCliente = idCliente, nome = nome, telefone = telefone)

                val response = api.criarCliente(novoCliente)

                _clientes.value += novoCliente

                Log.d("API: ", "Cliente adicionado com sucesso, $response")
            }
            catch (e : Exception){
                e.printStackTrace()
            }
            finally {
                _isLoading.value = false
            }
        }
    }

    fun excluirCliente(id : Int){
        viewModelScope.launch {
            try {
                val response = api.deletarCliente(id)
                Log.d("API: ", "Cliente deletado com sucesso")
            }
            catch (e : HttpException){
                e.printStackTrace()
            }
            finally {
                _isLoading.value = false
            }
        }
    }
}