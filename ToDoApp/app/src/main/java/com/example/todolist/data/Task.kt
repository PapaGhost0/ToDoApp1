package com.example.todolist.data

data class Task(
    val id: Long = System.currentTimeMillis(),
    val listId: Long,
    val name: String,
    val time: Long
)
