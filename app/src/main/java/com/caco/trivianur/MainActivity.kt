package com.caco.trivianur

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.caco.trivianur.ui.navigation.MainNavigation
import com.caco.trivianur.ui.theme.TriviaNurTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint //Uygulanan injectionların aktif edileceğini belirtmek için yazarız..
// dagger-hilt imizi başlatmış olduk..

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TriviaNurTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(
                        modifier = Modifier.fillMaxSize().padding(innerPadding)
                    ) {
                        MainNavigation()
                    }
                }
            }
        }
    }
}


