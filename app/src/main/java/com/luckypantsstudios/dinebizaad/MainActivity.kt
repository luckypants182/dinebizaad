package com.luckypantsstudios.dinebizaad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomToolbar() {
    Column {
        TopAppBar(
            title = {
                Text(
                    text = "Din4 Bizaad",
                    fontFamily = MyFontFamily,
                    modifier = Modifier.padding(start = 10.dp)
                )
            },
            navigationIcon = {
                Image(
                    painter = painterResource(R.drawable.navajo_flag),
                    contentDescription = "Navajo Flag",
                    modifier = Modifier
                        .size(50.dp)
                        .padding(start = 8.dp)
                )
            },
            actions = {
                IconButton(onClick = { /* Handle settings click */ }) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = Color.White
                    )
                }
            }
        )
        HorizontalDivider(
            thickness = 1.dp,
            color = Color.Gray,
            modifier = Modifier.offset(y = (-6).dp)
        )
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DineBizaadTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize(),
//                        .windowInsetsPadding(WindowInsets.systemBars),
                    topBar = { CustomToolbar() },
                ) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        } 
    }
}

val MyFontFamily = FontFamily(Font(R.font.verdana_navajo))

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Ya'1t44h $name",
        modifier = modifier,
        fontFamily = MyFontFamily
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DineBizaadTheme {
        Greeting("Android")
    }
}