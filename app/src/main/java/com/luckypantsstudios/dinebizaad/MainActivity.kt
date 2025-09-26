package com.luckypantsstudios.dinebizaad

import android.os.Bundle
import android.content.pm.ActivityInfo
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.luckypantsstudios.dinebizaad.navigation.AppNavigation
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        enableEdgeToEdge()
        setContent {
            DineBizaadTheme {
                AppNavigation()
            }
        } 
    }
}