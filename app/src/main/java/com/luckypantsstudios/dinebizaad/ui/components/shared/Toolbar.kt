package com.luckypantsstudios.dinebizaad.ui.components.shared

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Toolbar(
    title: String,
    onBackClick: () -> Unit = {}
) {
    Column {
        TopAppBar(
            title = {
                Text(
                    text = title,
                    fontSize = AppConstants.defaultFontSize,
                    fontFamily = AppConstants.defaultEnglishFontFamily,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = onBackClick
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_arrow_back_ios_new_24),
                        contentDescription = stringResource(R.string.back_button_description),
                        modifier = Modifier.size(AppConstants.defaultIconSize)
                    )
                }
            },
            actions = {
                // Invisible spacer to balance the navigation icon
                IconButton(
                    onClick = { },
                    enabled = false
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_arrow_back_ios_new_24),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary
                    )
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ToolbarPreview() {
    DineBizaadTheme {
        Toolbar("Test Title")
    }
}

@Preview(showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun ToolbarDarkPreview() {
    DineBizaadTheme {
        Toolbar("Test Title")
    }
}
