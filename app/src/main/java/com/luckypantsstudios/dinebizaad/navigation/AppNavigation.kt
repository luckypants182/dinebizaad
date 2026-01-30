package com.luckypantsstudios.dinebizaad.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.data.letter.LetterDataProvider
import com.luckypantsstudios.dinebizaad.data.word.WordDataProvider
import com.luckypantsstudios.dinebizaad.ui.components.letter.LettersView
import com.luckypantsstudios.dinebizaad.ui.components.MainView
import com.luckypantsstudios.dinebizaad.ui.components.ColorsView
import com.luckypantsstudios.dinebizaad.ui.components.NumbersView
import com.luckypantsstudios.dinebizaad.ui.components.ShapesView
import com.luckypantsstudios.dinebizaad.ui.components.flashcard.FlashcardView

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = MainView
    ) {
        composable<MainView> {
            MainView(navController = navController)
        }
        composable<AlphabetsView> {
            LettersView(
                navController = navController,
                title = stringResource(R.string.alphabets_view_title),
                letters = LetterDataProvider.getAlphabets()
            )
        }
        composable<ConsonantsView> {
            LettersView(
                navController = navController,
                title = stringResource(R.string.consonants_view_title),
                letters = LetterDataProvider.getConsonants()
            )
        }
        composable<VowelsView> {
            LettersView(
                navController = navController,
                title = stringResource(R.string.vowels_view_title),
                letters = LetterDataProvider.getVowels()
            )
        }
        composable<FlashcardsView> {
            FlashcardView(
                navController = navController,
                letters = LetterDataProvider.getConsonants() + LetterDataProvider.getVowels()
            )
        }
        composable<NumbersView> {
            NumbersView(
                navController = navController,
                title = stringResource(R.string.numbers_view_title),
                numbers = WordDataProvider.getOneThroughThirty()
            )
        }
        composable<ColorsView> {
            ColorsView(
                navController = navController,
                title = stringResource(R.string.colors_view_title),
                colors = WordDataProvider.getColors()
            )
        }
        composable<ShapesView> {
            ShapesView(
                navController = navController,
                title = stringResource(R.string.shapes_view_title),
                shapes = WordDataProvider.getShapes()
            )
        }
    }
}
