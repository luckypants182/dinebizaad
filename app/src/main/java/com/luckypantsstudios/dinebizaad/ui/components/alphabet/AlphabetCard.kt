package com.luckypantsstudios.dinebizaad.ui.components.alphabet

import android.content.res.Configuration
import android.media.MediaPlayer
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.data.Letter
import com.luckypantsstudios.dinebizaad.data.enums.LetterType
import com.luckypantsstudios.dinebizaad.ui.theme.AppFonts
import com.luckypantsstudios.dinebizaad.ui.theme.DarkBlue
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun AlphabetCard(
    alphabet: Letter,
    isPlaying: Boolean,
    onPlayClicked: (Int) -> Unit,
    onPlayCompleted: () -> Unit
) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) {
                alphabet.femaleVoice?.let { soundId ->
                    try {
                        onPlayClicked(alphabet.id)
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
                        Log.e("AlphabetCard", "Error playing sound: ${e.message}")
                        onPlayCompleted()
                    }
                }
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isPlaying)
                MaterialTheme.colorScheme.primary
            else
                DarkBlue
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(5.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AlphabetText(text = alphabet.navajoLetter)
        }
    }
}

@Composable
fun AlphabetText(text: String) {
    Text(
        text = text,
        fontFamily = AppFonts.VerdanaNavajo,
        style = MaterialTheme.typography.headlineMedium,
        color = Color.White,
        textAlign = TextAlign.Center,
    )
}


@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun AlphabetCardViewPreviewDark() {
    DineBizaadTheme {
        val letter = Letter(id = 1, navajoLetter = "a", null, null, LetterType.VOWEL)
        AlphabetCard(alphabet = letter,
            isPlaying = false,
            onPlayClicked = {},
            onPlayCompleted = {}
        )
    }
}