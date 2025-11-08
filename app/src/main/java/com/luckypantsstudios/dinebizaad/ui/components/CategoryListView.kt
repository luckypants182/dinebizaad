package com.luckypantsstudios.dinebizaad.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.luckypantsstudios.dinebizaad.constants.AppConstants
import com.luckypantsstudios.dinebizaad.data.category.Category
import com.luckypantsstudios.dinebizaad.data.category.CategoryDataProvider
import com.luckypantsstudios.dinebizaad.ui.theme.DineBizaadTheme

@Composable
fun CategoryListView(
    onCategoryClick: (Category) -> Unit = {}
) {
    val categories = CategoryDataProvider.getCategories()
    val groupedCategories = categories.groupBy { it.section }
    var expandedSections by remember {
        mutableStateOf(groupedCategories.keys.associateWith { true })
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        groupedCategories.forEach { (section, categoriesInSection) ->
            item {
                SectionHeader(
                    sectionTitle = stringResource(section.displayName),
                    isExpanded = expandedSections[section] ?: false,
                    onToggle = {
                        expandedSections = expandedSections.toMutableMap().apply {
                            this[section] = !(this[section] ?: false)
                        }
                    }
                )
            }
            if (expandedSections[section] == true) {
                items(categoriesInSection) { category ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onCategoryClick(category)
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiary
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CategoryIcon(category = category)
                            Spacer(modifier = Modifier.width(12.dp))
                            CategoryContent(category = category)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(
    sectionTitle: String,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() }
            .padding(vertical = 8.dp, horizontal = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = sectionTitle,
            fontSize = AppConstants.defaultSectionFontSize,
            fontFamily = AppConstants.defaultEnglishFontFamily,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = if (isExpanded) Icons.Default.KeyboardArrowDown else Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = if (isExpanded) "Collapse section" else "Expand section",
            tint = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun CategoryIcon(category: Category) {
    Box(
        modifier = Modifier
            .width(50.dp)
            .height(50.dp)
            .background(
                color = MaterialTheme.colorScheme.secondary,
                shape = RoundedCornerShape(5.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        category.iconResource?.let { iconRes ->
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = category.title,
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(AppConstants.defaultIconSize)
            )
        } ?: category.iconString?.let { iconString ->
            Text(
                text = iconString,
                fontSize = AppConstants.categoryIconStringFontSize,
                fontFamily = AppConstants.defaultEnglishFontFamily,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun CategoryContent(category: Category) {
    Column {
        Text(
            text = category.title,
            fontSize = AppConstants.categoryTitleFontSize,
            fontFamily = AppConstants.defaultEnglishFontFamily,
            color = MaterialTheme.colorScheme.onSurface
        )
        category.description?.let { description ->
            Text(
                text = description,
                fontSize = AppConstants.categoryDescriptionFontSize,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true,
    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun CategoryListDarkPreview() {
    DineBizaadTheme {
        CategoryListView()
    }
}
