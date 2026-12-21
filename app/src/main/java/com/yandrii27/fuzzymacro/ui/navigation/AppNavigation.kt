package com.yandrii27.fuzzymacro.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yandrii27.fuzzymacro.ui.screens.macros.MacrosScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.NewMacroScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.OptionSection
import com.yandrii27.fuzzymacro.ui.screens.newMacro.OptionType
import com.yandrii27.fuzzymacro.ui.screens.newMacro.actions.files.FilesScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.actions.files.writeToFile.WriteToFileScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.app.AppSelector
import com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.app.AppTriggerScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.date.DateTimeTriggerChoiceScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.date.datetime.DateTimeScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.date.interval.IntervalScreen
import com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.location.LocationScreen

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
                                    OptionType.LOCATION -> navController.navigate("location")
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
                                    OptionType.FILES -> navController.navigate("files")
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
                                    OptionType.LOCATION -> navController.navigate("location")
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

            composable("dateTime") {
                DateTimeTriggerChoiceScreen(
                    onBackClick = { navController.popBackStack() },
                    onDateTimeChoiceClick = { navController.navigate("dateTimePicker") },
                    onIntervalChoiceClick = { navController.navigate("intervalPicker") }
                )
            }

            composable("dateTimePicker") {
                DateTimeScreen(
                    onBackClick = { navController.popBackStack() },
                    onSaveClick = { navController.navigate("newMacro") }
                )
            }

            composable("intervalPicker") {
                IntervalScreen(
                    onBackClick = { navController.popBackStack() },
                    onSaveClick = { navController.navigate("newMacro") }
                )
            }

            composable("files") {
                FilesScreen(
                    onBackClick = { navController.popBackStack() },
                    onReadFromFileClick = { navController.navigate("newMacro") },
                    onWriteToFileClick = { navController.navigate("writeToFile") }
                )
            }

            composable("writeToFile") {
                WriteToFileScreen(
                    onBackClick = { navController.popBackStack() },
                    onSaveClick = { _, _ -> navController.navigate("newMacro") }
                )
            }

            composable("location") {
                LocationScreen(
                    onBackClick = { navController.popBackStack() },
                    onSaveClick = { _, _, _, _ -> navController.navigate("newMacro") }
                )
            }
        }
    }
}