package com.example.lab08

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.room.Room
import com.example.lab08.data.TaskDatabase
import com.example.lab08.ui.TaskScreen
import com.example.lab08.ui.TaskViewModel
import com.example.lab08.ui.theme.Lab08Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Base de datos Room (capa Model) e inyección en el ViewModel
        val db = Room.databaseBuilder(
            applicationContext,
            TaskDatabase::class.java,
            "task_db"
        ).build()
        val viewModel = TaskViewModel(db.taskDao())

        setContent {
            Lab08Theme {
                TaskScreen(viewModel)
            }
        }
    }
}
