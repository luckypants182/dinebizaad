package com.luckypantsstudios.dinebizaad.ui.components.letter

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.data.letter.Letter
import com.luckypantsstudios.dinebizaad.data.letter.LetterDataProvider
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun LettersListView(letters: List<Letter>) {
    var playingLetterId by remember { mutableStateOf<Int?>(null) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        modifier = Modifier
            .padding(AppConstants.defaultTopPadding)
            .fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(letters) { letter ->
            LetterCard(
                letter = letter,
                isPlaying = playingLetterId == letter.id,
                onPlayClicked = { letterId ->
                    playingLetterId = letterId
                },
                onPlayCompleted = {
                    playingLetterId = null
                }
            )
        }
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun LettersListViewPreviewDark() {
    DineBizaadTheme {
        val letters: List<Letter> = LetterDataProvider.getAlphabets()
        LettersListView(letters = letters)
    }
}