package com.caco.trivianur.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.caco.trivianur.ui.screen.CategoryScreen
import com.caco.trivianur.ui.screen.QuestionScreen
import com.caco.trivianur.ui.viewmodel.QuestionViewModel

@Composable
fun MainNavigation() {
    val viewModel : QuestionViewModel = hiltViewModel()
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        //Öncelikle kategori seçim ekranına yönlendirmesi için
        startDestination = NavigationScreens.SCREEN_CATEGORY.name
    ) {
        composable(route = NavigationScreens.SCREEN_CATEGORY.name){
            CategoryScreen(navController)
        }

        composable(route = "${NavigationScreens.SCREEN_QUESTION.name}/{selectedCategory}",
            arguments = listOf(navArgument("selectedCategory"){ type= NavType.StringType })
        ){ navBackStackEntry ->
            QuestionScreen(
                viewModel = viewModel,
                selectedCategory = navBackStackEntry.arguments?.getString("selectedCategory")!!
            )

        }

    }
}

