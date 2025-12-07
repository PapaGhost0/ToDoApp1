package com.example.todolist.data

object ToDoRepository {
    val lists = mutableListOf<ToDoList>()
    val tasks = mutableListOf<Task>()

    fun addList(list: ToDoList) = lists.add(list)
    fun addTask(task: Task) = tasks.add(task)

    fun getTasks(listId: Long) = tasks.filter { it.listId == listId }
}
