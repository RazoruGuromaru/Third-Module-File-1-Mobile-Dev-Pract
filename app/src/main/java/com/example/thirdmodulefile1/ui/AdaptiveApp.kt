package com.example.thirdmodulefile1.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.thirdmodulefile1.ui.navigation.Counter
import com.example.thirdmodulefile1.ui.navigation.Details
import com.example.thirdmodulefile1.ui.navigation.Home
import com.example.thirdmodulefile1.ui.screen.AdaptiveHomeScreen
import com.example.thirdmodulefile1.ui.screen.CounterScreen
import com.example.thirdmodulefile1.ui.screen.DetailsScreen

@Composable
fun AdaptiveApp(
    windowWidthSizeClass: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val isHome = (currentRoute == null) || (currentRoute == HOME_ROUTE)
    val isDetails = currentRoute != null && currentRoute.startsWith(DETAILS_ROUTE)

    val screenTitle = when {
        isDetails -> backStackEntry?.toRoute<Details>()?.itemTitle ?: TITLE_DETAILS
        currentRoute == COUNTER_ROUTE -> TITLE_COUNTER
        else -> TITLE_HOME
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = screenTitle) },
                navigationIcon = {
                    if (!isHome) {
                        TextButton(onClick = { navController.popBackStack() }) {
                            Text(text = "Назад")
                        }
                    }
                },
                actions = {
                    TextButton(
                        onClick = {
                            navController.navigate(Counter) { launchSingleTop = true }
                        },
                    ) {
                        Text(text = TITLE_COUNTER)
                    }
                },
            )
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Home,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable<Home> {
                AdaptiveHomeScreen(
                    windowWidthSizeClass = windowWidthSizeClass,
                    onItemClick = { item -> navController.navigate(Details(item.title)) },
                )
            }

            composable<Details> { entry ->
                val details: Details = entry.toRoute()
                DetailsScreen(itemTitle = details.itemTitle)
            }

            composable<Counter> {
                CounterScreen()
            }
        }
    }
}

private val HOME_ROUTE: String = Home::class.qualifiedName.orEmpty()
private val DETAILS_ROUTE: String = Details::class.qualifiedName.orEmpty()
private val COUNTER_ROUTE: String = Counter::class.qualifiedName.orEmpty()

private const val TITLE_HOME = "Модуль 3 — Карточки"
private const val TITLE_DETAILS = "Details"
private const val TITLE_COUNTER = "Счётчик"
