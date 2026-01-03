package com.example.final_lydialaurentia.network

import com.example.final_lydialaurentia.model.Todo
import retrofit2.http.GET

interface ApiService {
    @GET("todos")
    suspend fun getTodos(): List<Todo>
}