package com.example

import kotlinx.serialization.Serializable

@Serializable
data class ToDoItem(
    val id: Int = 0,
    val title: String,
    val completed: Boolean
)
