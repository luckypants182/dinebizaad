package com.luckypantsstudios.dinebizaad.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.ui.components.shared.AppBackground
import com.luckypantsstudios.dinebizaad.ui.components.shared.Toolbar
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun SoundsIntroductionView(navController: NavController) {
    AppBackground {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                Toolbar(
                    title = String(),
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(top = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Introduction to Navajo Sounds",
                    fontFamily = AppConstants.defaultEnglishFontFamily,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                )

                Text(
                    text = "The Navajo language — Din4 Bizaad — is unique and beautiful. It uses special tones and nasal sounds that change the meaning of words. Learning these sounds is the first step to speaking correctly and understanding how Navajo words work. UPDATE THIS",
                    fontFamily = AppConstants.defaultFontFamily,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(20.dp)
                )

                TonalSoundsSection()
                NasalSoundsSection()
            }
        }
    }
}

@Composable
fun TonalSoundsSection() {
    Row(
        verticalAlignment =  Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp)
    ){
        Icon(
            painter = painterResource(id = R.drawable.counter_1_24),
            contentDescription = "Tonal Sound Icon",
            tint = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Tonal Sounds",
            fontFamily = AppConstants.defaultEnglishFontFamily,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(start = 8.dp)
        )
    }

    Text(
        text = "In Navajo, tone means the pitch or sound level of your voice. High Tone is marked with an acute accent (´) over the vowel, while Low Tone has no mark. The tone can change the meaning of a word completely.",
        fontFamily = AppConstants.defaultEnglishFontFamily,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(start = 20.dp, top = 8.dp, end = 20.dp)
    )

    Column(
        modifier = Modifier.padding(20.dp)
    ) {
        // Header Row
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Vowel",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Example",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Phonetic",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Data Row
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "a",
                    style = MaterialTheme.typography.bodyMedium,
                    fontFamily = AppConstants.defaultEnglishFontFamily,
                    )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "sh7ma",
                    style = MaterialTheme.typography.bodyMedium,
                    fontFamily = AppConstants.defaultFontFamily,
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "'a' as in father",
                    style = MaterialTheme.typography.bodyMedium,
                    fontFamily = AppConstants.defaultEnglishFontFamily,
                    )
            }
        }

        // Data Row
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Row 1 Col 1",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Row 1 Col 2",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Row 1 Col 3",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

@Composable
fun NasalSoundsSection() {
    Row(
        verticalAlignment =  Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp)
    ){
        Icon(
            painter = painterResource(id = R.drawable.counter_2_24),
            contentDescription = "Nasal Sound Icon",
            tint = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Nasal Sounds",
            fontFamily = AppConstants.defaultEnglishFontFamily,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(start = 8.dp)
        )
    }

    Text(
        text = "Nasal sounds are made by letting air flow through the nose while pronouncing a vowel. You’ll recognize nasal vowels by the ogonek (˛) mark under the letter.",
        fontFamily = AppConstants.defaultEnglishFontFamily,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(start = 20.dp, top = 8.dp)
    )

    Column(
        modifier = Modifier.padding(20.dp)
    ) {
        // Header Row
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Column 1",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Column 2",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(MaterialTheme.colorScheme.primary)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Column 3",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Data Row
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Row 1 Col 1",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Row 1 Col 2",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Row 1 Col 3",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        // Data Row
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Row 1 Col 1",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Row 1 Col 2",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, MaterialTheme.colorScheme.outline)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Row 1 Col 3",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun SoundsIntroductionViewPreviewDark() {
    DineBizaadTheme {
        SoundsIntroductionView(
            navController = rememberNavController()
        )
    }
}