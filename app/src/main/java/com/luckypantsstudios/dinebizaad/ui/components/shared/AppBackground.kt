package com.luckypantsstudios.dinebizaad.ui.components.shared

import android.annotation.SuppressLint
import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun BackgroundImage(xOffsetFraction: Float, yOffsetFraction: Float) {
    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        val xOffset = maxWidth * xOffsetFraction
        val yOffset = maxHeight * yOffsetFraction

        Image(
            painter = painterResource(id = R.drawable.background_image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .offset(x = xOffset, y = yOffset),
            contentScale = ContentScale.Crop,
            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primary)
        )
    }
}

@Composable
fun AppBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        BackgroundImage(xOffsetFraction = 0.3f, yOffsetFraction = 0.13f)
        BackgroundImage(xOffsetFraction = -0.3f, yOffsetFraction = 0.58f)

        content()
    }
}

@Preview(showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun AppPreviewDark() {
    DineBizaadTheme {
        AppBackground {}
    }
}