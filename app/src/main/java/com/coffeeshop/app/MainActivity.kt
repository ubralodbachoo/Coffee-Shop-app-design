package com.coffeeshop.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.coffeeshop.app.navigation.CoffeeNavGraph
import com.coffeeshop.app.ui.theme.CoffeeShopTheme

/**
 * MainActivity - აპლიკაციის მთავარი Activity
 * აქედან იწყება მთელი აპლიკაცია
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            // აპლიკაციის Theme
            CoffeeShopTheme {
                // Surface არის Container ყველა UI ელემენტისთვის
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // NavController - აკონტროლებს გვერდებს შორის Navigation-ს
                    val navController = rememberNavController()
                    
                    // Navigation Graph - ყველა გვერდის კავშირი
                    CoffeeNavGraph(navController = navController)
                }
            }
        }
    }
}

