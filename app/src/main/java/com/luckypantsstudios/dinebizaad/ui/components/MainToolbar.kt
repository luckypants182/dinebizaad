package com.luckypantsstudios.dinebizaad.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainToolbar() {
    Column {
        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.toolbar_title),
                    fontFamily = AppConstants.defaultFontFamily,
                    style = MaterialTheme.typography.displaySmall,
                    modifier = Modifier.padding(start = 10.dp)
                )
            },
            navigationIcon = {
                Image(
                    painter = painterResource(R.drawable.navajo_flag),
                    contentDescription = stringResource(R.string.navajo_flag_description),
                    modifier = Modifier
                        .size(50.dp)
                        .padding(start = 8.dp)
                )
            },
            actions = {
                IconButton(onClick = { /* Handle settings click */ }) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = stringResource(R.string.settings_description),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainToolbarPreview() {
    DineBizaadTheme {
        MainToolbar()
    }
}

@Preview(showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun MainToolbarDarkPreview() {
    DineBizaadTheme {
        MainToolbar()
    }
}
