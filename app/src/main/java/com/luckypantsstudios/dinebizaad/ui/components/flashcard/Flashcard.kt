package com.luckypantsstudios.dinebizaad.ui.components.flashcard

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.data.letter.Letter
import com.luckypantsstudios.dinebizaad.data.enums.LetterType
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun Flashcard(
    letter: Letter,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Card(
            modifier = Modifier
                .height(500.dp),
            colors = CardDefaults.cardColors(
                MaterialTheme.colorScheme.secondary
            )
        ) {
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = letter.navajoLetter,
                        fontFamily = AppConstants.defaultFontFamily,
                        fontSize = AppConstants.flashcardLetterFontSize,
                        color = MaterialTheme.colorScheme.onSurface,
                    )

                    letter.navajoWord?.let {
                        Text(
                            text = it.replaceFirstChar { char -> char.uppercase() },
                            fontFamily = AppConstants.defaultFontFamily,
                            fontSize = AppConstants.flashcardNavajoWordFontSize,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    letter.englishWord?.let {
                        Text(
                            text = it.replaceFirstChar { char -> char.uppercase() },
                            fontFamily = AppConstants.defaultEnglishFontFamily,
                            fontSize = AppConstants.flashcardEnglishWordFontSize,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    letter.imageResource?.let {
                        Image(
                            painter = painterResource(it),
                            contentDescription = "letter image",
                            modifier = Modifier
                                .size(250.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 20.dp, end = 20.dp)
                        .size(40.dp)
                        .background(
                            color = MaterialTheme.colorScheme.onSurface,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.outline_volume_up_24),
                        contentDescription = null,
                        modifier = Modifier
                            .size(35.dp),
                        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.secondary)
                    )
                }
            }
        }

        FlashcardButtons(
            onPreviousClick = onPreviousClick,
            onNextClick = onNextClick
        )
    }
}

@Composable
fun FlashcardButtons(
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        Box(
            modifier = Modifier
                .height(45.dp)
                .weight(1f)
                .background(
                    color = MaterialTheme.colorScheme.secondary,
                    shape = RoundedCornerShape(8.dp)
                )
                .clickable { onPreviousClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.outline_arrow_back_ios_new_24),
                contentDescription = "Previous",
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(AppConstants.defaultIconSize)
            )
        }

        Box(
            modifier = Modifier
                .height(45.dp)
                .weight(1f)
                .background(
                    color = MaterialTheme.colorScheme.secondary,
                    shape = RoundedCornerShape(8.dp)
                )
                .clickable { onNextClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.outline_arrow_forward_ios_24),
                contentDescription = "Next",
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(AppConstants.defaultIconSize)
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
        Flashcard(
            letter = letter,
            onPreviousClick = {},
            onNextClick = {}
        )
    }
}