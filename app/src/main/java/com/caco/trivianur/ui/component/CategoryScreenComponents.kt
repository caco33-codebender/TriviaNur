package com.caco.trivianur.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AllInclusive
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Games
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.SpatialAudioOff
import androidx.compose.material.icons.filled.Sports
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.caco.trivianur.ui.navigation.NavigationScreens
import com.caco.trivianur.ui.theme.Color1DarkRed
import com.caco.trivianur.ui.theme.Color1Pink
import com.caco.trivianur.ui.theme.FontumBarla001livanur
import com.caco.trivianur.ui.theme.FontumBarla012souvenirdemibt
import com.caco.trivianur.ui.viewmodel.QuestionCategories

@Composable
fun CategoryContent(
    navController: NavController
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2)
    ) {
        items(QuestionCategories.entries){ category ->
            val allCategory = when(category){
                QuestionCategories.IMANIBILLAH -> Pair(QuestionCategories.IMANIBILLAH, Icons.Default.Mosque)
                QuestionCategories.MELEKLER -> Pair(QuestionCategories.MELEKLER, Icons.Default.AllInclusive)
                QuestionCategories.KITAPLAR -> Pair(QuestionCategories.KITAPLAR, Icons.Default.Book)
                QuestionCategories.PEYGAMBERLER -> Pair(QuestionCategories.PEYGAMBERLER, Icons.Default.SpatialAudioOff)
                QuestionCategories.AHIRETGUNU -> Pair(QuestionCategories.AHIRETGUNU, Icons.Default.AccessTime)
                QuestionCategories.KADER -> Pair(QuestionCategories.KADER, Icons.Default.Balance)
            }
            CategoryContentItem(
                navController = navController,
                category = allCategory
            )
        }
    }
}

@Composable
fun CategoryContentItem(
    navController: NavController,
    category: Pair<QuestionCategories, ImageVector>
) {
    Card(
        onClick = {
            navController.navigate(route = "${NavigationScreens.SCREEN_QUESTION.name}/${category.first.name}")
        },
        modifier = Modifier.size(200.dp)
            .padding(10.dp)
            .border(1.dp, Color1Pink, RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
                .background(Color1DarkRed),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                modifier = Modifier.size(80.dp),
                imageVector = category.second,
                contentDescription = "Category Icon",
                tint = androidx.compose.ui.graphics.Color.White
            )
            Text(
                modifier = Modifier.padding(10.dp),
                text = category.first.name,
                 style = MaterialTheme.typography.titleMedium,
                fontSize = 17.sp,
                fontFamily = FontumBarla012souvenirdemibt,
                color = androidx.compose.ui.graphics.Color.White,
            )
        }
    }
}

//önizlemesini görmek için bu fonksiyon yazıldı..
@Preview
@Composable
private fun CategoryContentItemPreview(
    navController: NavController = rememberNavController(),
    category: Pair<QuestionCategories, ImageVector> = Pair(QuestionCategories.IMANIBILLAH, Icons.Default.Public)
) {
    CategoryContentItem(navController,category)
}
