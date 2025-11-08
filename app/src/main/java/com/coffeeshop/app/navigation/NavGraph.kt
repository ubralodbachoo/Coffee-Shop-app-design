package com.coffeeshop.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.coffeeshop.app.screens.DetailScreen
import com.coffeeshop.app.screens.WelcomeScreen

/**
 * Navigation რუტები - გვერდების სახელები
 */
object Routes {
    const val WELCOME = "welcome"
    const val DETAIL = "detail"
}

/**
 * Navigation Graph - აკავშირებს ყველა გვერდს
 */
@Composable
fun CoffeeNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Routes.WELCOME
    ) {
        // Welcome Screen - პირველი გვერდი
        composable(Routes.WELCOME) {
            WelcomeScreen(
                onGetStartedClick = {
                    // "Get Started" ღილაკზე დაჭერისას გადადის Detail-ზე
                    navController.navigate(Routes.DETAIL)
                }
            )
        }

        // Detail Screen - მესამე გვერდი
        composable(Routes.DETAIL) {
            DetailScreen(
                onBackClick = {
                    // უკან ღილაკზე დაჭერისას ბრუნდება უკან
                    navController.popBackStack()
                }
            )
        }
    }
}

