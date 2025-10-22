package com.luckypantsstudios.dinebizaad.ui.components.letter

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
import com.luckypantsstudios.dinebizaad.data.letter.Letter
import com.luckypantsstudios.dinebizaad.data.letter.LetterDataProvider
import com.luckypantsstudios.dinebizaad.ui.components.shared.AppBackground
import com.luckypantsstudios.dinebizaad.ui.components.shared.Toolbar
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun LettersView(
    navController: NavController,
    title: String,
    letters: List<Letter>,
    content: @Composable (List<Letter>) -> Unit = { LettersListView(it) }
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
                content(letters)
            }
        }
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun LettersViewPreviewDark() {
    DineBizaadTheme {
        val alphabets: List<Letter> = LetterDataProvider.getAlphabets()

        LettersView(
            navController = rememberNavController(),
            title = stringResource(R.string.alphabets_view_title),
            letters = alphabets,
            content = { LettersListView(it) }
        )
    }
}