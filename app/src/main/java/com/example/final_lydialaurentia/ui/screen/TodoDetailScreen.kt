package com.example.final_lydialaurentia.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.final_lydialaurentia.model.Todo

@Composable
fun TodoDetailScreen(todo: Todo) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Nama: Lydia Laurentia")
        Text(text = "NIM: 2702251283")
        Text(text = "Title: ${todo.title}")
        Text(text = "Completed: ${todo.completed}")
    }
}