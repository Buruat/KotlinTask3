package ru.mirea.korushkinns.lesson3.data

data class Task (
    val id: Int,
    val title: String,
    val description: String = "",
    val category: String,
    var isCompleted: Boolean = false
)