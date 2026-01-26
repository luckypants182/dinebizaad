package com.luckypantsstudios.dinebizaad.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.data.enums.CategoryType
import com.luckypantsstudios.dinebizaad.navigation.AlphabetsView
import com.luckypantsstudios.dinebizaad.navigation.ConsonantsView
import com.luckypantsstudios.dinebizaad.navigation.VowelsView
import com.luckypantsstudios.dinebizaad.navigation.FlashcardsView
import com.luckypantsstudios.dinebizaad.navigation.NumbersView
import com.luckypantsstudios.dinebizaad.navigation.SoundsIntroductionView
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
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(top = AppConstants.defaultTopPadding, start = 8.dp, end = 4.dp)
            ) {
                CategoryListView { category ->
                    if (category.categoryType == CategoryType.SOUNDS_INTRODUCTION) {
                        navController.navigate(SoundsIntroductionView)
                    }
                    if (category.categoryType == CategoryType.ALPHABETS) {
                        navController.navigate(AlphabetsView)
                    }
                    if (category.categoryType == CategoryType.CONSONANTS) {
                        navController.navigate(ConsonantsView)
                    }
                    if (category.categoryType == CategoryType.VOWELS) {
                        navController.navigate(VowelsView)
                    }
                    if (category.categoryType == CategoryType.SOUNDS_REVIEW) {
                        navController.navigate(FlashcardsView)
                    }
                    if (category.categoryType == CategoryType.NUMBERS) {
                        navController.navigate(NumbersView)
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