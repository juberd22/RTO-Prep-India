package org.rtolibre.app

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.rtolibre.app.ui.AppViewModel
import org.rtolibre.app.ui.screens.HistoryScreen
import org.rtolibre.app.ui.screens.HomeScreen
import org.rtolibre.app.ui.screens.MockExamScreen
import org.rtolibre.app.ui.screens.PracticeScreen
import org.rtolibre.app.ui.screens.QuestionBankScreen
import org.rtolibre.app.ui.screens.RoadSignsScreen
import org.rtolibre.app.ui.screens.RtoGuideScreen
import org.rtolibre.app.ui.screens.SettingsScreen
import org.rtolibre.app.ui.theme.RTOLibreTheme

private const val NAV_ANIM_MS = 220

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        preferHighestRefreshRate()

        setContent {
            val vm: AppViewModel = viewModel()
            val prefs by vm.preferences.collectAsState()
            val navController = rememberNavController()

            RTOLibreTheme(themeMode = prefs.themeMode) {
                NavHost(
                    navController = navController,
                    startDestination = "home",
                    enterTransition = {
                        slideInHorizontally(
                            initialOffsetX = { fullWidth -> (fullWidth * 0.14f).toInt() },
                            animationSpec = tween(NAV_ANIM_MS, easing = FastOutSlowInEasing)
                        ) + fadeIn(animationSpec = tween(NAV_ANIM_MS, easing = FastOutSlowInEasing))
                    },
                    exitTransition = {
                        slideOutHorizontally(
                            targetOffsetX = { fullWidth -> -(fullWidth * 0.08f).toInt() },
                            animationSpec = tween(NAV_ANIM_MS, easing = FastOutSlowInEasing)
                        ) + fadeOut(animationSpec = tween(NAV_ANIM_MS / 2))
                    },
                    popEnterTransition = {
                        slideInHorizontally(
                            initialOffsetX = { fullWidth -> -(fullWidth * 0.08f).toInt() },
                            animationSpec = tween(NAV_ANIM_MS, easing = FastOutSlowInEasing)
                        ) + fadeIn(animationSpec = tween(NAV_ANIM_MS, easing = FastOutSlowInEasing))
                    },
                    popExitTransition = {
                        slideOutHorizontally(
                            targetOffsetX = { fullWidth -> (fullWidth * 0.14f).toInt() },
                            animationSpec = tween(NAV_ANIM_MS, easing = FastOutSlowInEasing)
                        ) + fadeOut(animationSpec = tween(NAV_ANIM_MS / 2))
                    }
                ) {
                    composable("home") {
                        HomeScreen(
                            prefs = prefs,
                            onToggleLanguage = { vm.toggleLanguage() },
                            onNavigate = { route -> navController.navigate(route) }
                        )
                    }
                    composable("question_bank") {
                        QuestionBankScreen(
                            language = prefs.language,
                            bookmarkedIds = prefs.bookmarkedIds,
                            initialBookmarksOnly = false,
                            onToggleBookmark = { vm.toggleBookmark(it) },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("question_bank_saved") {
                        QuestionBankScreen(
                            language = prefs.language,
                            bookmarkedIds = prefs.bookmarkedIds,
                            initialBookmarksOnly = true,
                            onToggleBookmark = { vm.toggleBookmark(it) },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("road_signs") {
                        RoadSignsScreen(
                            language = prefs.language,
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("practice") {
                        PracticeScreen(
                            language = prefs.language,
                            bookmarkedIds = prefs.bookmarkedIds,
                            onToggleBookmark = { vm.toggleBookmark(it) },
                            onRecordAnswer = { vm.recordPracticeAnswer(it) },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("mock_exam") {
                        MockExamScreen(
                            language = prefs.language,
                            onExamFinished = { score, total, passed, timeTaken ->
                                vm.saveExamResult(score, total, passed, timeTaken)
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("rto_guide") {
                        RtoGuideScreen(
                            language = prefs.language,
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("history") {
                        HistoryScreen(
                            prefs = prefs,
                            onClearProgress = { vm.clearProgress() },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("settings") {
                        SettingsScreen(
                            prefs = prefs,
                            onSelectLanguage = { vm.setLanguage(it) },
                            onSelectTheme = { vm.setThemeMode(it) },
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }

    /**
     * Requests the highest refresh rate supported by the display at the current resolution
     * so animations, scrolling, and transitions adapt smoothly to 90Hz / 120Hz / 144Hz panels.
     */
    private fun preferHighestRefreshRate() {
        val currentDisplay = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            display
        } else {
            @Suppress("DEPRECATION")
            windowManager.defaultDisplay
        } ?: return

        val currentMode = currentDisplay.mode
        val bestMode = currentDisplay.supportedModes
            .filter { it.physicalWidth == currentMode.physicalWidth && it.physicalHeight == currentMode.physicalHeight }
            .maxByOrNull { it.refreshRate }
            ?: return

        if (bestMode.modeId != currentMode.modeId) {
            val params = window.attributes
            params.preferredDisplayModeId = bestMode.modeId
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                params.preferredRefreshRate = bestMode.refreshRate
            }
            window.attributes = params
        }
    }
}
