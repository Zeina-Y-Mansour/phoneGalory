package com.example.phoneshow.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.phoneshow.data.phoneList
import com.example.phoneshow.ui.screens.*

// تعريف المسارات
object Routes {
    const val SPLASH   = "splash"
    const val LOGIN    = "login"
    const val REGISTER = "register"
    const val PHONE_LIST   = "phone_list"
    const val PHONE_DETAIL = "phone_detail/{phoneId}"

    fun phoneDetail(id: Int) = "phone_detail/$id"
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController  = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(navController)
        }
        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }
        composable(Routes.REGISTER) {
            RegisterScreen(navController)
        }
        composable(Routes.PHONE_LIST) {
            PhoneListScreen(navController)
        }
        composable(Routes.PHONE_DETAIL) { backStackEntry ->
            val phoneId = backStackEntry.arguments
                ?.getString("phoneId")?.toInt() ?: 1
            val phone = phoneList.first { it.id == phoneId }
            PhoneDetailScreen(phone, navController)
        }
    }
}