package com.example.phoneshow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.phoneshow.navigation.NavGraph
import com.example.phoneshow.ui.theme.PhoneShowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PhoneShowTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}