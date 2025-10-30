package com.dbordet.gcd.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.dbordet.gcd.ui.gcd.GcdScreen
import com.dbordet.gcd.ui.gcd.MainViewModel
import com.dbordet.gcd.ui.theme.GCDTestTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GCDTestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GcdScreen(
                        state = viewModel.state.collectAsState().value,
                        event = { viewModel.handleEvent(it) },
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }
}
