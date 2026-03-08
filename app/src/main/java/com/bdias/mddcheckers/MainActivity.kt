package com.bdias.mddcheckers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bdias.mddcheckers.ui.navigation.MddCheckersNavHost
import com.bdias.mddcheckers.ui.theme.MddCheckersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MddCheckersTheme {
                MddCheckersNavHost()
            }
        }
    }
}
