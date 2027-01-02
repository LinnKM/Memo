package com.example.memo

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.memo.core.common.screen.SplashScreen
import com.example.memo.core.navigation.HomePage
import com.example.memo.core.navigation.SettingsPage
import com.example.memo.core.navigation.SplashPage
import com.example.memo.core.navigation.WelcomePage
import com.example.memo.feature.home_main.presentation.screen.HomeMainPage
import com.example.memo.feature.welcome.presentation.screen.WelcomeScreen
import com.example.memo.ui.settings.SettingsScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val rootBackStack = rememberNavBackStack(SplashPage)

    NavDisplay(
        modifier = modifier,
        backStack = rootBackStack,
        entryProvider = entryProvider {
            entry<SplashPage> {
                SplashScreen(
                    onFinishLoading = { isWelcomePassed ->
                        rootBackStack.remove(SplashPage)
                        if (isWelcomePassed) {
                            rootBackStack.add(HomePage)
                        } else {
                            rootBackStack.add(WelcomePage)
                        }
                    }
                )
            }

            entry<WelcomePage> {
                WelcomeScreen(
                    onNavigateToHome = {
                        rootBackStack.remove(WelcomePage)
                        rootBackStack.add(HomePage)
                    }
                )
            }

            entry<HomePage> {
                HomeMainPage(
                    onOpenSettings = {
                        rootBackStack.add(SettingsPage)
                    }
                )
            }

            entry<SettingsPage> {
                SettingsScreen(
                    onBack = {
                        if (rootBackStack.size > 1) {
                            rootBackStack.removeAt(rootBackStack.lastIndex)
                        }
                    }
                )
            }
        }
    )
}
