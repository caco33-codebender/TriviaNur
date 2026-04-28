package com.caco.trivianur.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.caco.trivianur.ui.component.CategoryContent
import com.caco.trivianur.ui.theme.Color1DarkRed
import com.caco.trivianur.ui.theme.Color2SamuaRengi
import com.caco.trivianur.ui.theme.FontumBarlaAriaScript

@Composable
fun CategoryScreen(
    navController: NavController,
) {
    Scaffold( // tüm ekranımızı kaplayacak bir scaffold vermiş oluyoruz..
        modifier = Modifier.fillMaxSize()
    ){ //eğer bir topBar veya bottomBar eklersek süslü parantez içerisindeki contentti
        //boşluklu olarak vermemize yarıyor innerPadding parametresi..
            innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .background(Color2SamuaRengi)
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Trivia Nur",
                style = TextStyle(
                    fontSize = 55.sp,
                    fontFamily = FontumBarlaAriaScript,
                    color = Color1DarkRed
                )
            )
            Spacer(Modifier.height(33.dp))

            CategoryContent(navController)
        }

    }
}
