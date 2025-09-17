package com.luckypantsstudios.dinebizaad.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luckypantsstudios.dinebizaad.data.Category
import com.luckypantsstudios.dinebizaad.data.CategoryDataProvider
import com.luckypantsstudios.dinebizaad.ui.theme.AppFonts

@Composable
fun CategoryList() {
    val categories = CategoryDataProvider.getCategories()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories) { category ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(

                    containerColor = Color.Transparent
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CategoryIcon()
                    Spacer(modifier = Modifier.width(12.dp))
                    CategoryContent(category = category)
                }
            }
        }
    }
}

@Composable
private fun CategoryIcon() {
    Box(
        modifier = Modifier
            .width(40.dp)
            .height(40.dp)
            .background(
                color = Color.DarkGray,
                shape = RoundedCornerShape(5.dp)
            )
    )
}

@Composable
private fun CategoryContent(category: Category) {
    Column {
        Text(
            text = category.title,
            fontSize = 20.sp,
            fontFamily = AppFonts.VerdanaNavajo
        )
        category.description?.let { description ->
            Text(
                text = description,
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}