package com.luckypantsstudios.dinebizaad.ui.components.flashcard

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.data.Letter
import com.luckypantsstudios.dinebizaad.data.enums.LetterType
import com.luckypantsstudios.dinebizaad.ui.theme.AppFonts
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun Flashcard(
    letter: Letter,
) {
    Card(
        modifier = Modifier
            .fillMaxSize(),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ){
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = letter.navajoLetter,
                    fontFamily = AppFonts.TimesNewRomanNavajo,
                    fontSize = 165.sp,
                )
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            color = Color.White,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.outline_volume_up_24),
                        contentDescription = null,
                        modifier = Modifier
                            .size(35.dp),
                        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primary)
                    )
                }
            }

            letter.navajoWord?.let {
                Text(
                    text = it,
                    fontFamily = AppFonts.TimesNewRomanNavajo,
                    fontSize = 50.sp,
                )
            }

            letter.englishWord?.let {
                Text(
                    text = it,
                    fontFamily = AppFonts.TimesNewRomanNavajo,
                    fontSize = 30.sp
                )
            }

            Image(
                painter = painterResource(R.drawable.corn),
                contentDescription = "corn",
                modifier = Modifier
                    .size(250.dp)
            )
        }
    }
}


@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun FlashcardPreviewDark() {
    DineBizaadTheme {
        val letter = Letter(id = 1, navajoLetter = "33", null, null, LetterType.VOWEL, "naad33'", "corn")
        Flashcard(letter = letter)
    }
}