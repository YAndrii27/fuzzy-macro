package com.yandrii27.fuzzymacro.ui.navigation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.yandrii27.fuzzymacro.R
import com.yandrii27.fuzzymacro.ui.screens.macros.MacrosScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.NewMacroScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.OptionSection
import com.yandrii27.fuzzymacro.ui.screens.newMacro.OptionType
import com.yandrii27.fuzzymacro.ui.screens.newMacro.app.AppSelector
import com.yandrii27.fuzzymacro.ui.screens.newMacro.app.AppTriggerScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.date.DateTimeScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.date.DateTimeTriggerChoiceScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.date.IntervalScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "macros",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("macros") {
                MacrosScreen(
                    onNewMacroClick = { navController.navigate("newMacro") }
                )
            }

            composable("newMacro") {
                NewMacroScreen(
                    onBackClick = { navController.popBackStack() },
                    onOptionClick = { section, optionType ->
                        when (section) {
                            OptionSection.TRIGGER -> {
                                when (optionType) {
                                    OptionType.APP -> navController.navigate("appSelector")
                                    OptionType.DEVICE_STATE -> {}
                                    OptionType.DATE_OR_TIME -> navController.navigate("dateTime")
                                    OptionType.LOCATION -> {}
                                    OptionType.SETTINGS -> {}
                                    OptionType.FILES -> {}
                                    OptionType.NOTIFICATIONS -> {}
                                }
                            }

                            OptionSection.ACTION -> {
                                when (optionType) {
                                    OptionType.APP -> {}
                                    OptionType.DEVICE_STATE -> {}
                                    OptionType.SETTINGS -> {}
                                    OptionType.FILES -> {}
                                    OptionType.NOTIFICATIONS -> {}
                                    OptionType.LOCATION -> {}
                                    else -> {}
                                }
                            }

                            OptionSection.LIMITATION -> {
                                when (optionType) {
                                    OptionType.APP -> {}
                                    OptionType.DEVICE_STATE -> {}
                                    OptionType.DATE_OR_TIME -> {}
                                    OptionType.LOCATION -> {}
                                    OptionType.SETTINGS -> {}
                                    OptionType.FILES -> {}
                                    OptionType.NOTIFICATIONS -> {}
                                }
                            }
                        }
                    }
                )
            }

            composable("appSelector") {
                AppSelector(
                    onBackClick = { navController.popBackStack() },
                    onAppChoice = { packageName ->
                        navController.navigate("appTrigger/$packageName")
                    }
                )
            }

            composable("appTrigger/{packageName}") { navBackStackEntry ->
                val packageName = navBackStackEntry.arguments?.getString("packageName")

                packageName?.let { name ->
                    AppTriggerScreen(
                        packageName = name,
                        onBackClick = { navController.popBackStack() },
                        onSelect = { navController.navigate("newMacro") }
                    )
                }
            }
        }
    }
}