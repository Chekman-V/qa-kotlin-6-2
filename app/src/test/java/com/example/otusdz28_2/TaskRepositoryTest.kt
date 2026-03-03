package com.example.otusdz28_2

import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlinx.coroutines.test.runTest
import kotlin.test.*


class TaskRepositoryTest {
    private val mockWebServer = MockWebServer()
    private lateinit var repository: TaskRepository

    @Before
    fun open_server() {
        mockWebServer.start()
        val retrofit = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = retrofit.create(TaskApi::class.java)
        repository = TaskRepository(api)
    }

    @After
    fun close_server() {
        mockWebServer.shutdown()
    }

    @Test
    fun test_createTask() = runTest {
        mockWebServer.enqueue(MockResponse()
            .setResponseCode(200)
            .setBody("""{
  "id": 1,
  "title": "Test Task",
  "isCompleted": false
}
""".trim())
        )

        val result = repository.createTask("Test Task")
        assertTrue(result.isSuccess)
        assertEquals("Test Task", result.getOrThrow().title)
        val request = mockWebServer.takeRequest()
        assertEquals("POST", request.method)
        assertEquals("/tasks", request.path)
        assertTrue(request.body.readUtf8().contains("Test Task"))
    }

    @Test
    fun test_getAllTasks() = runTest {
        mockWebServer.enqueue(MockResponse()
            .setResponseCode(200)
            .setBody("""[
        {
            "id": 1,
            "title": "Task 1",
            "isCompleted": false
        },
        {
            "id": 2,
            "title": "Task 2",
            "isCompleted": false
        }
    ]""".trim()))

        val result = repository.getAllTasks()
        assertTrue(result.isSuccess)
        assertEquals(2, result.getOrThrow().size)
        assertEquals("Task 1", result.getOrThrow()[0].title)
        val request = mockWebServer.takeRequest()
        assertEquals("GET", request.method)
        assertEquals("/tasks", request.path)
    }

    @Test
    fun test_deleteTask() = runTest {
        mockWebServer.enqueue(MockResponse()
            .setResponseCode(204)
        )
        val result = repository.deleteTask(1L)
        assertTrue(result.isSuccess)
        val request = mockWebServer.takeRequest()
        assertEquals("DELETE", request.method)
        assertEquals("/tasks/1", request.path)
    }
}