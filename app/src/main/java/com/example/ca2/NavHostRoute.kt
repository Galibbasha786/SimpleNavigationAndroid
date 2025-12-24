package com.example.ca2

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun NavHostRoute(){
    var nav=rememberNavController()
    NavHost(
        navController = nav,
        startDestination = "start",
        modifier = Modifier.padding(10.dp)
    ){
        composable("start") { StartScreen(nav) }
        composable(
            route="display/{name}/{quantity}",
            arguments = listOf(
                navArgument("name"){type= NavType.StringType},
                navArgument("quantity"){type= NavType.IntType}
            )
        ) { backStackEntry->
            var name=backStackEntry.arguments?.getString("name")
            var quantity=backStackEntry.arguments?.getInt("quantity")
            DisplayScreen(name,quantity)
        }
    }
}