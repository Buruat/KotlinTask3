package ru.mirea.korushkinns.lesson3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import ru.mirea.korushkinns.lesson3.data.Task

class TaskViewModel : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    private var nextId = 1

    fun addTask(title: String, description: String, category: String) {
        viewModelScope.launch {
            val newTask = Task(
                id = nextId++,
                title = title,
                description = description,
                category = category
            )
            _tasks.value = _tasks.value + newTask
        }
    }

    fun updateTask(taskId: Int, isCompleted: Boolean) {
        viewModelScope.launch {
            _tasks.value = _tasks.value.map { task ->
                if (task.id == taskId) {
                    task.copy(isCompleted = isCompleted)
                } else {
                    task
                }
            }
        }
    }

    fun deleteTask(taskId: Int) {
        viewModelScope.launch {
            _tasks.value = _tasks.value.filter { it.id != taskId }
        }
    }
}