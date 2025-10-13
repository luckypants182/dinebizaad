package com.luckypantsstudios.dinebizaad.ui.components.number

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.data.word.Word
import com.luckypantsstudios.dinebizaad.data.word.WordDataProvider
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun NumbersListView(numbers: List<Word>) {
    LazyColumn(
        modifier = Modifier
            .padding(AppConstants.defaultTopPadding),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(numbers) { number ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.secondary)
            )
            {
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
        }
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun NumbersListViewPreviewDark() {
    DineBizaadTheme {
        val numbers: List<Word> = WordDataProvider.getOneThroughThirty()
        NumbersListView(numbers = numbers)
    }
}