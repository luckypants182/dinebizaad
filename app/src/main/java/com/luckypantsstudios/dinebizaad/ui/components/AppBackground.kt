package com.luckypantsstudios.dinebizaad.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.ui.theme.DarkBlueGrey
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun AppBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.background_image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .offset(x = 130.dp, y = 110.dp),
            contentScale = ContentScale.Crop,
            colorFilter = ColorFilter.tint(DarkBlueGrey)
        )

        Image(
            painter = painterResource(id = R.drawable.background_image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .offset(x = (-130).dp, y = 475.dp),
            contentScale = ContentScale.Crop,
            colorFilter = ColorFilter.tint(DarkBlueGrey)
        )

        content()
    }
}

@Preview(showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun AppPreviewDark() {
    DineBizaadTheme {
        AppBackground {}
    }
}


