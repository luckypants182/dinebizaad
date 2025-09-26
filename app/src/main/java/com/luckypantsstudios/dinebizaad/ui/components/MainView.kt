package com.luckypantsstudios.dinebizaad.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.luckypantsstudios.dinebizaad.navigation.AlphabetsView
import com.luckypantsstudios.dinebizaad.ui.components.shared.AppBackground
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun MainView(
    navController: NavController
) {
    AppBackground {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = { MainToolbar() },
        ) { innerPadding ->
            Column(
                modifier = Modifier.padding(innerPadding)
            ) {
                CategoryListView { category ->
                    if (category.id == 1) {
                        navController.navigate(AlphabetsView)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun MainScreenPreviewDark() {
    DineBizaadTheme {
        MainView(navController = rememberNavController())
    }
}