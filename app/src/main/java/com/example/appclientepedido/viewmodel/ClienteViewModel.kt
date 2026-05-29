package com.example.appclientepedido.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appclientepedido.model.Cliente
import com.example.appclientepedido.service.RetrofitAppApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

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

                RetrofitAppApi.apiService.criarCliente(novoCliente)
            }
            catch (e : Exception){

            }

            Log.d("BOTÂO", "Cliente criado")
        }
    }

    suspend fun excluirCliente(id : Int){
        try {
            api.deletarCliente(id)
        }
        catch (e : Exception){
            e.printStackTrace()
        }
        finally {
            _isLoading.value = false
        }
    }
}