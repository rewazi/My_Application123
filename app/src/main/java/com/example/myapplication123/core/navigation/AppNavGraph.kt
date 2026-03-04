package com.example.myapplication123.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.composable

import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import com.example.myapplication123.feature_profile.ui.ProfileScreen
import com.example.myapplication123.feauter_create.ui.CreateScreen
import com.example.myapplication123.feauter_home.ui.*
import com.example.myapplication123.feautere_blog.logic.BlogViewModel


@Composable
fun AppNavGraph(
    navController: NavHostController,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    blogViewModel: BlogViewModel
){
    NavHost(
        navController = navController,
        startDestination = AppDestanation.HOME

    ){
        composable(AppDestanation.HOME){
            HomeScreen(
                posts = blogViewModel.posts,
                onPostClick = {postId ->
                    navController.navigate(AppDestanation.postDetailRoute(postId))
                })}
        composable(AppDestanation.CREATE) {
            CreateScreen(onSavePost = { title, content ->
            blogViewModel.addPost(title, content)
            navController.navigate(AppDestanation.HOME) {
                launchSingleTop = true
            }
            })
        }
        composable(AppDestanation.PROFILE){
            ProfileScreen(
                darkTheme = darkTheme,
                onDarkThemeChange
            ) }
    }
}


