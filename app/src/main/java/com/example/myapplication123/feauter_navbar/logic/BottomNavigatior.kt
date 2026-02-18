package com.example.myapplication123.feauter_navbar.logic


import androidx.navigation.NavHostController
import com.example.myapplication123.core.navigation.AppDestanation

class BottomBarNavigator(
    private val navController: NavHostController
) {
    fun goHome(){
        navController.navigate(AppDestanation.HOME){
            launchSingleTop = true
        }

    }
    fun goCreate(){
        navController.navigate(AppDestanation.CREATE){
            launchSingleTop = true
        }

    }
    fun goProfile(){
        navController.navigate(AppDestanation.PROFILE){
            launchSingleTop = true
        }

    }

}