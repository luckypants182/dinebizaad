package com.luckypantsstudios.dinebizaad.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.ui.theme.AppFonts
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainToolbar() {
    Column {
        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.toolbar_title),
                    fontFamily = AppFonts.VerdanaNavajo,
                    fontSize = 24.sp,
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
                        tint = Color.White
                    )
                }
            }
        )
        HorizontalDivider(
            thickness = 1.dp,
            color = Color.Gray,
            modifier = Modifier.offset(y = (-6).dp)
        )
    }
}

//@Preview(showBackground = true)
//@Composable
//fun MainToolbarPreview() {
//    DineBizaadTheme {
//        MainToolbar()
//    }
//}

@Preview(showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun MainToolbarDarkPreview() {
    DineBizaadTheme {
        MainToolbar()
    }
}
