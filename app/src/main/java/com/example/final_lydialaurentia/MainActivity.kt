package com.example.final_lydialaurentia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.final_lydialaurentia.model.Todo
import com.example.final_lydialaurentia.ui.screen.TodoDetailScreen
import com.example.final_lydialaurentia.ui.screen.TodoListScreen
import com.google.gson.Gson

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "todo_list") {
        composable("todo_list") {
            TodoListScreen(onItemClick = {
                val todoJson = Gson().toJson(it)
                navController.navigate("todo_detail/$todoJson")
            })
        }
        composable(
            route = "todo_detail/{todo}",
            arguments = listOf(navArgument("todo") { type = NavType.StringType })
        ) { backStackEntry ->
            val todoJson = backStackEntry.arguments?.getString("todo")
            val todo = Gson().fromJson(todoJson, Todo::class.java)
            TodoDetailScreen(todo = todo)
        }
    }
}