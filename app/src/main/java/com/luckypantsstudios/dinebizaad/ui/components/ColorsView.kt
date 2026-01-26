package com.luckypantsstudios.dinebizaad.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.data.word.Word
import com.luckypantsstudios.dinebizaad.ui.components.word.WordListView
import com.luckypantsstudios.dinebizaad.ui.components.shared.AppBackground
import com.luckypantsstudios.dinebizaad.ui.components.shared.Toolbar
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun ColorsView(
    navController: NavController,
    title: String,
    colors: List<Word>,
    content: @Composable (List<Word>) -> Unit = { WordListView(it) }
) {
    AppBackground {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                Toolbar(
                    title = title,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier.padding(innerPadding)
            ) {
                content(colors)
            }
        }
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ColorsViewPreviewDark() {
    DineBizaadTheme {
        val colors = listOf(
            Word(id = 1, word = "Red", navajoWord = "[ich77"),
            Word(id = 2, word = "Black", navajoWord = "[izhin"),
            Word(id = 3, word = "Yellow", navajoWord = "[itso")
        )
        ColorsView(
            navController = rememberNavController(),
            title = stringResource(R.string.colors_view_title),
            colors = colors
        )
    }
}