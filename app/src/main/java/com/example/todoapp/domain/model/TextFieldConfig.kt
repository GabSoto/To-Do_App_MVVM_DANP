package com.example.todoapp.domain.model

data class TextFieldConfig(
    val label: String,
    val placeholder: String,
    val singleLine: Boolean = true
)