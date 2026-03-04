package com.example.myapplication123

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapplication123.core.navigation.AppNavGraph
import com.example.myapplication123.core.settings.ThemePreferences
import com.example.myapplication123.feauter_navbar.logic.BottomBarNavigator
import com.example.myapplication123.feauter_navbar.logic.ui.AppBottomBar

import com.example.myapplication123.ui.theme.MyApplication123Theme
import  com.example.myapplication123.feautere_blog.logic.BlogViewModel
import kotlinx.coroutines.launch

//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Scaffold
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.remember
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.modifier.modifierLocalOf
//import androidx.navigation.compose.rememberNavController
//import androidx.navigationevent.compose.rememberNavigationEventState
//import com.example.myapplication123.core.navigation.AppDestanation
//import com.example.myapplication123.core.navigation.AppNavGraph
//
//
//@Composable
//fun SimpleBottomBar(
//    onHomeClick: () -> Unit,
//    oncreateClick: () -> Unit,
//    onprofileClick: () -> Unit,
//
//){}
//
//@Composable
//fun AppEntry(){
//    val navController = rememberNavController()
//
//    Scaffold(
//        bottomBar = {
//            SimpleBottomBar(
//                onHomeClick = {
//                    navController.navigate(AppDestanation.HOME){
//                        launchSingleTop = true
//                    }
//                },
//                oncreateClick = {
//                    navController.navigate(AppDestanation.CREATE){
//                        launchSingleTop = true
//                    }
//                },
//                onprofileClick = {
//                    navController.navigate(AppDestanation.PROFILE){
//                        launchSingleTop=true
//                    }
//                }
//            )
//        }
//    ) {innerPadding ->
//        Box(modifier = Modifier.padding(innerPadding)){
//            AppNavGraph(navController = navController)
//        }
//    }
//
//}

class MainActivity : ComponentActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val context = LocalContext.current
            val themePrefs = remember { ThemePreferences(context) }
            val darkTheme by themePrefs.darkModeFlow.collectAsState(initial = false)
            MyApplication123Theme (
                darkTheme = darkTheme,
                dynamicColor = false
            ) {
                AppEntry(
                    darkTheme = darkTheme,
                    onDarkThemeChange = { enabled ->
                        lifecycleScope.launch {
                            themePrefs.setDarkMode(enabled)
                        }
                    }
                )
            }
        }
    }
@Composable
fun AppEntry(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit
){
    val navController = rememberNavController()
    val navigator = remember(navController) { BottomBarNavigator(navController) }
    val blogViewModel: BlogViewModel = viewModel()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            AppBottomBar(
                currentRoute = currentRoute,
                onHomeClick = {navigator.goHome()},
                onCreateClick = {navigator.goCreate()},
                onProfileClick = {navigator.goProfile()}
            )


        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            AppNavGraph(
                navController = navController,
                darkTheme = darkTheme,
                onDarkThemeChange = onDarkThemeChange,
                blogViewModel = blogViewModel
            )
        }
    }
}
}

/*
package com.example.blogi
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.blogi.core.navigation.AppNavGraph
import com.example.blogi.feature_navbar.logic.BottomBarNavigator
import com.example.blogi.feature_navbar.ui.AppBottomBar
import com.example.blogi.ui.theme.BlogiTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceStateState: Bundle?) {
        super.onCreate(savedInstanceStateState)
        enableEdgeToEdge()
        setContent {
            AppEntry ()
        }
    }
}
@Composable
fun AppEntry() {
    val navController = rememberNavController()
    val navigator = remember(navController) { BottomBarNavigator(navController) }
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    Scaffold(
        bottomBar = {
            AppBottomBar(
                currentRoute = currentRoute,
                onHomeClick = { navigator.goHome() },
                onCreateClick = {navigator.goCreate() },
                onProfileClick = { navigator.goProfile() }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            AppNavGraph(navController = navController)
        }
    }
}
*/
