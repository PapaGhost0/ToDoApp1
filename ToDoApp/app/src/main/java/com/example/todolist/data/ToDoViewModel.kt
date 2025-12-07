package com.example.todolist.data

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ToDoViewModel : ViewModel() {

    val lists = MutableLiveData<List<ToDoList>>(emptyList())
    val tasks = MutableLiveData<List<Task>>(emptyList())

    fun addList(list: ToDoList) {
        ToDoRepository.addList(list)
        lists.value = ToDoRepository.lists.toList()
    }

    fun addTask(task: Task) {
        ToDoRepository.addTask(task)
        tasks.value = ToDoRepository.tasks.toList()
    }

    fun loadTasks(listId: Long) {
        tasks.value = ToDoRepository.getTasks(listId)
    }
}
