package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.app

data class AppSelectorUiState(
    val isLoading: Boolean = true,
    val apps: List<AppItem> = emptyList(),
    val filteredApps: List<AppItem> = emptyList(),
    val searchQuery: String = "",
    val error: String = ""
)