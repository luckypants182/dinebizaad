package com.luckypantsstudios.dinebizaad.ui.components.shared

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.luckypantsstudios.dinebizaad.R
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
                    fontSize = 24.sp,
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = onBackClick
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_arrow_back_ios_new_24),
                        contentDescription = stringResource(R.string.back_button_description)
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
