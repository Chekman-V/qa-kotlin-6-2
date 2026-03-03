package com.example.otusdz28_2

data class Task(
    val id: Long,
    val title: String,
    var isCompleted: Boolean = false
)