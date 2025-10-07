package com.luckypantsstudios.dinebizaad.ui.components.flashcard

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.luckypantsstudios.dinebizaad.data.Letter
import com.luckypantsstudios.dinebizaad.data.enums.LetterType
import com.luckypantsstudios.dinebizaad.ui.components.shared.AppBackground
import com.luckypantsstudios.dinebizaad.ui.components.shared.Toolbar
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun FlashcardView(
    navController: NavController,
    letters: List<Letter>
) {
    val shuffledLetters = remember(letters) { letters.shuffled() }
    var currentIndex by remember { mutableIntStateOf(0) }

    AppBackground {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                Toolbar(
                    title = "${currentIndex + 1}/${shuffledLetters.size}",
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            },
            bottomBar = {
                FlashcardBottomToolbar(
                    onPreviousClick = {
                        if (currentIndex > 0) {
                            currentIndex--
                        }
                    },
                    onNextClick = {
                        if (currentIndex < shuffledLetters.size - 1) {
                            currentIndex++
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier.padding(innerPadding)
            ) {
                if (shuffledLetters.isNotEmpty()) {
                    Flashcard(letter = shuffledLetters[currentIndex])
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun FlashcardViewPreviewDark() {
    DineBizaadTheme {
        val letters = listOf(
            Letter(id = 1, navajoLetter = "33", null, null, LetterType.VOWEL, "naad33", "corn"),
            Letter(id = 2, navajoLetter = "ee", null, null, LetterType.VOWEL, "naaee", "example"),
            Letter(id = 3, navajoLetter = "ii", null, null, LetterType.VOWEL, "naaii", "sample")
        )

        FlashcardView(
            navController = rememberNavController(),
            letters = letters
        )
    }
}
