package com.example.appclientepedido.service

import com.example.appclientepedido.model.Cliente
import com.example.appclientepedido.model.Pedido
import com.google.gson.Gson
import okhttp3.Response
import retrofit2.http.*

interface IService {
    @GET("clientes")
    suspend fun getClientes(): List<Cliente>

    @GET("clientes/{id}")
    suspend fun getClientePorId(@Path("id") id: Int): Cliente

    @POST("clientes")
    suspend fun criarCliente(@Body cliente: Cliente): Cliente

    @PUT("clientes/{id}")
    suspend fun atualizarCliente(@Path("id") id: Int, @Body cliente: Cliente): Cliente

    @DELETE("clientes/{id}")
    suspend fun deletarCliente(@Path("id") id: Int): Cliente

    @GET("pedidos")
    suspend fun getPedidos(): List<Pedido>
}