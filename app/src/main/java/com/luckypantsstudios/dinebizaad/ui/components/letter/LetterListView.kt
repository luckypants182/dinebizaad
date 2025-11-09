package com.luckypantsstudios.dinebizaad.ui.components.letter

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.data.letter.Letter
import com.luckypantsstudios.dinebizaad.data.letter.LetterDataProvider
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun LettersListView(letters: List<Letter>) {
    val context = LocalContext.current

    var playingLetterId by remember { mutableStateOf<Int?>(null) }
    val groupedLetters = remember(letters) {
        letters.filter { it.syllableType != null }.groupBy { it.syllableType }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        modifier = Modifier
            .padding(AppConstants.defaultTopPadding)
            .fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (letters.isEmpty()) {
            item(span = { GridItemSpan(4) }) {
                EmptyStateComponent()
            }
        } else if (groupedLetters.isNotEmpty()) {
            groupedLetters.forEach { (syllableType, lettersInGroup) ->
                item(span = { GridItemSpan(4) } ) {
                    Text(
                        text = syllableType?.getDisplayName(context) ?: stringResource(R.string.default_string_error),
                        fontFamily = AppConstants.defaultFontFamily,
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
                items(lettersInGroup) { letter ->
                    LetterCard(
                        letter = letter,
                        playingLetterId = playingLetterId,
                        onPlayingLetterChanged = { newPlayingLetterId ->
                            playingLetterId = newPlayingLetterId
                        }
                    )
                }
            }
        } else {
            items(letters) { letter ->
                LetterCard(
                    letter = letter,
                    playingLetterId = playingLetterId,
                    onPlayingLetterChanged = { newPlayingLetterId ->
                        playingLetterId = newPlayingLetterId
                    }
                )
            }
        }
    }
}

@Composable
fun LetterCard(letter: Letter, playingLetterId: Int?, onPlayingLetterChanged: (Int?) -> Unit) {
    LetterCard(
        letter = letter,
        isPlaying = playingLetterId == letter.id,
        onPlayClicked = { letterId ->
            onPlayingLetterChanged(letterId)
        },
        onPlayCompleted = {
            onPlayingLetterChanged(null)
        }
    )
}

@Composable
fun EmptyStateComponent() {
    Column(
        modifier = Modifier
            .height(300.dp)
            .padding(32.dp)
            .background(MaterialTheme.colorScheme.primary),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.no_letters_available),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.check_back_later),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun LettersListViewPreviewDark_Alphabets() {
    DineBizaadTheme {
        val letters: List<Letter> = LetterDataProvider.getAlphabets()
        LettersListView(letters = letters)
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun LettersListViewPreviewDark_Vowels() {
    DineBizaadTheme {
        val letters: List<Letter> = LetterDataProvider.getVowels()
        LettersListView(letters = letters)
    }
}