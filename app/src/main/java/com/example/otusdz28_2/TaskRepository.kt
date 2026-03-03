package com.example.otusdz28_2

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class TaskRepository(private val api: TaskApi) {

    suspend fun createTask(title: String): Result<Task> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.createTask(Task(0L, title))
                if (response.isSuccessful) {
                    Result.success(response.body()!!)
                } else {
                    Result.failure(Exception("Ошибка сервера: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun getAllTasks(): Result<List<Task>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getAllTasks()
                if (response.isSuccessful) {
                    Result.success(response.body() ?: emptyList())
                } else {
                    Result.failure(Exception("Ошибка сервера: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun deleteTask(id: Long): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.deleteTask(id)
                if (response.isSuccessful) {
                    Result.success(Unit)
                } else {
                    Result.failure(Exception("Ошибка сервера: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}