package com.example.todolist.data

data class ToDoList(
    val id: Long = System.currentTimeMillis(),
    val name: String
)
