package com.luckypantsstudios.dinebizaad.ui.components.word

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.data.word.Word
import com.luckypantsstudios.dinebizaad.data.word.WordDataProvider
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun WordListView(words: List<Word>) {
    var playingNumberId by remember { mutableStateOf<Int?>(null) }

    LazyColumn(
        modifier = Modifier
            .padding(AppConstants.defaultTopPadding),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(words) { number ->
            WordCard(
                word = number,
                isPlaying = playingNumberId == number.id,
                onPlayClicked = { letterId ->
                    playingNumberId = letterId
                },
                onPlayCompleted = {
                    playingNumberId = null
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
fun WordListViewPreviewDark() {
    DineBizaadTheme {
        val numbers: List<Word> = WordDataProvider.getOneThroughThirty()
        WordListView(words = numbers)
    }
}