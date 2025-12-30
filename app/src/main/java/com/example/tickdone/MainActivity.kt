package com.example.tickdone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.tickdone.Data.TodoDatabase
import com.example.tickdone.Ui_.TodoViewModel
import com.example.tickdone.Ui_.TodoViewModelFactory
import com.example.tickdone.Ui_.components.TodoListScreen
import com.example.tickdone.ui.theme.TickDoneTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Initialize Database and ViewModel manually (Simulating Dependency Injection)
        val database = TodoDatabase.getDatabase(applicationContext)
        val viewModelFactory = TodoViewModelFactory(database.todoDao())
        val viewModel = ViewModelProvider(this, viewModelFactory)[TodoViewModel::class.java]


        setContent {
            TickDoneTheme {
                TodoListScreen(viewModel = viewModel)
            }
        }
    }
}

