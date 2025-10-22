package com.luckypantsstudios.dinebizaad.ui.components.number

import android.content.res.Configuration
import android.media.MediaPlayer
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.data.word.Word
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun NumberCard(
    number: Word,
    isPlaying: Boolean,
    onPlayClicked: (Int) -> Unit,
    onPlayCompleted: () -> Unit
) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ){
                number.navajoSound?.let { soundId ->
                    try {
                        onPlayClicked(number.id)
                        val mediaPlayer = MediaPlayer.create(context, soundId)
                        if (mediaPlayer == null) {
                            onPlayCompleted()
                            return@let
                        }
                        mediaPlayer.setOnCompletionListener { mp ->
                            mp.release()
                            onPlayCompleted()
                        }
                        mediaPlayer.setOnErrorListener { mp: MediaPlayer, what: Int, extra: Int ->
                            mp.release()
                            onPlayCompleted()
                            true
                        }
                        mediaPlayer.start()
                    } catch (e: Exception) {
                        Log.e("LetterCard", "Error playing sound: ${e.message}")
                        onPlayCompleted()
                    }
                }
             },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isPlaying)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.secondary
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        NumberText(number = number)
    }
}

@Composable
fun NumberText(number: Word) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 15.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = number.word + " - ",
            fontSize = AppConstants.defaultFontSize,
            fontFamily = AppConstants.defaultEnglishFontFamily,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = number.navajoWord,
            fontSize = AppConstants.defaultFontSize,
            fontFamily = AppConstants.defaultFontFamily,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun LetterCardViewPreviewDark() {
    DineBizaadTheme {
        val word = Word(id = 1, word = "1", navajoWord = "t'11[a'7")
        NumberCard(
            word,
            isPlaying = false,
            onPlayClicked = {},
            onPlayCompleted = {}
        )
    }
}