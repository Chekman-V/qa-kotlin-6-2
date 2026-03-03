package com.example.otusdz28_2


import retrofit2.Response
import retrofit2.http.*


interface TaskApi {
    @POST("tasks")
    suspend fun createTask(@Body task: Task): Response<Task>
    @GET("tasks")
    suspend fun getAllTasks(): Response<List<Task>>
    @DELETE("tasks/{id}")
    suspend fun deleteTask(@Path("id") id: Long): Response<Unit>
}