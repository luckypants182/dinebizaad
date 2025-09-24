package com.luckypantsstudios.dinebizaad.ui.components.Alphabet

import android.content.res.Configuration
import android.media.MediaPlayer
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.data.Letter
import com.luckypantsstudios.dinebizaad.data.enums.LetterType
import com.luckypantsstudios.dinebizaad.ui.theme.AppFonts
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun AlphabetCard(
    alphabet: Letter,
    isPlaying: Boolean,
    onPlayClicked: (Int) -> Unit,
    onPlayCompleted: () -> Unit
) {
    val context = LocalContext.current
    val scale by animateFloatAsState(
        targetValue = if (isPlaying) 1.3f else 1f,
        label = "PlayButtonScale"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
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
            Spacer(modifier = Modifier.size(5.dp))
            PlayButton(
                scale = scale,
                onClick = {
                    alphabet.femaleVoice?.let { soundId ->
                        onPlayClicked(alphabet.id)
                        val mediaPlayer = MediaPlayer.create(context, soundId)
                        mediaPlayer?.apply {
                            setOnCompletionListener {
                                it.release()
                                onPlayCompleted()
                            }
                            start()
                        }
                    }
                }
            )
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

@Composable
fun PlayButton(
    scale: Float,
    onClick: () -> Unit
) {
    Icon(
        painter = painterResource(id = R.drawable.outline_play_circle_24),
        contentDescription = "Play audio",
        tint = Color.White,
        modifier = Modifier
            .size(24.dp)
            .scale(scale)
            .clickable { onClick() }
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