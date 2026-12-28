package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.AppContainer
import com.example.ui.PosViewModel
import com.example.ui.WuleleStockApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = AppContainer.getInstance(applicationContext)
        val viewModel = ViewModelProvider(
            this,
            PosViewModel.Factory(container)
        )[PosViewModel::class.java]

        setContent {
            WuleleStockApp(viewModel = viewModel)
        }
    }
}
