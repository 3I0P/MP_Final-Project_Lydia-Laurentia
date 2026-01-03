package com.example.final_lydialaurentia.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.final_lydialaurentia.model.Todo
import com.example.final_lydialaurentia.ui.viewmodel.TodoViewModel

@Composable
fun TodoListScreen(onItemClick: (Todo) -> Unit, viewModel: TodoViewModel = viewModel()) {
    val todos by viewModel.todos.collectAsState()

    LazyColumn {
        items(todos) {
            TodoItem(todo = it, onItemClick = onItemClick)
        }
    }
}

@Composable
fun TodoItem(todo: Todo, onItemClick: (Todo) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onItemClick(todo) },
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Column {
                Text(text = "Title: ${todo.title}")
                Text(text = "Completed: ${todo.completed}")
            }
        }
    }
}