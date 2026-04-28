package com.eco.myapplication.navigator

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.eco.myapplication.ui.screens.detail.DetailScreen
import com.eco.myapplication.ui.screens.home.HomeScreen
import com.eco.myapplication.ui.screens.home.HomeUiAction

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current // Lấy context màn hình dùng cho Toast

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onAction = { action ->
                    // Sử dụng "when" để rẽ nhánh xử lý dựa vào Action nhận được
                    when(action) {
                        is HomeUiAction.OnNavigateToDetail -> {
                            navController.navigate("detail") 
                        }
                        is HomeUiAction.OnBuyCoffeeClick -> {
                            Toast.makeText(context, "Đã mua Cà phê thành công!", Toast.LENGTH_SHORT).show()
                        }
                        is HomeUiAction.OnShowToast -> {
                            Toast.makeText(context, action.msg, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            )
        }
        
        composable("detail") {
            DetailScreen(
                onNavigateBack = { 
                    navController.popBackStack() 
                }
            )
        }
    }
}
