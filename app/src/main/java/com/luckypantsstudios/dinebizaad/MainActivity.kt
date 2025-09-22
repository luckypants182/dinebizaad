package com.luckypantsstudios.dinebizaad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.luckypantsstudios.dinebizaad.ui.components.AppBackground
import com.luckypantsstudios.dinebizaad.ui.components.MainToolbar
import com.luckypantsstudios.dinebizaad.ui.components.CategoryList
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DineBizaadTheme {
                MainScreen()
            }
        } 
    }
}

@Composable
private fun MainScreen() {
    AppBackground {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = { MainToolbar() },
        ) { innerPadding ->
            Column(
                modifier = Modifier.padding(innerPadding)
            ) {
                CategoryList()
            }
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun AppPreview() {
//    DineBizaadTheme {
//        MainScreen()
//    }
//}

@Preview(showBackground = true,
        uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun AppPreviewDark() {
    DineBizaadTheme {
        MainScreen()
    }
}
