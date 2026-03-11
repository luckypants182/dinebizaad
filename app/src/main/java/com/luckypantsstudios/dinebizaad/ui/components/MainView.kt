package com.luckypantsstudios.dinebizaad.ui.components

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.data.enums.CategoryType
import com.luckypantsstudios.dinebizaad.navigation.AlphabetsView
import com.luckypantsstudios.dinebizaad.navigation.ColorsView
import com.luckypantsstudios.dinebizaad.navigation.ConsonantsView
import com.luckypantsstudios.dinebizaad.navigation.VowelsView
import com.luckypantsstudios.dinebizaad.navigation.FlashcardsView
import com.luckypantsstudios.dinebizaad.navigation.NumbersView
import com.luckypantsstudios.dinebizaad.navigation.ShapesView
import com.luckypantsstudios.dinebizaad.ui.components.shared.AppBackground
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun MainView(
    navController: NavController
) {
    val context = LocalContext.current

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
                    when (category.categoryType) {
                        CategoryType.ALPHABETS -> navController.navigate(AlphabetsView)
                        CategoryType.CONSONANTS -> navController.navigate(ConsonantsView)
                        CategoryType.VOWELS -> navController.navigate(VowelsView)
                        CategoryType.SOUNDS_REVIEW -> navController.navigate(FlashcardsView)
                        CategoryType.NUMBERS -> navController.navigate(NumbersView)
                        CategoryType.COLORS -> navController.navigate(ColorsView)
                        CategoryType.SHAPES -> navController.navigate(ShapesView)
                        else -> {
                            Toast.makeText(
                                context,
                                "This view isn't created yet",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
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