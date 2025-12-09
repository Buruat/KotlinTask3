package ru.mirea.korushkinns.lesson3.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import ru.mirea.korushkinns.lesson3.data.Task

class TaskViewModel : ViewModel() {

    // Просто список в StateFlow
    val tasks = MutableStateFlow<List<Task>>(emptyList())

    fun addTask(title: String, description: String, category: String) {
        val newId = if (tasks.value.isEmpty()) 1 else tasks.value.last().id + 1
        val newTask = Task(id = newId, title = title, category = category, description = description)
        tasks.value = tasks.value + newTask
    }

    fun updateTask(taskId: Int) {
        tasks.value = tasks.value.map { task ->
            if (task.id == taskId) task.copy(isCompleted = !task.isCompleted)
            else task
        }
    }

    fun deleteTask(taskId: Int) {
        tasks.value = tasks.value.filter { it.id != taskId }
    }
}