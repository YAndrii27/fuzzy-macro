package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yandrii27.fuzzymacro.data.repository.AppSelectorRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppSelectorViewModel(
    private val repository: AppSelectorRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(AppSelectorUiState(isLoading = false))
    val uiState: StateFlow<AppSelectorUiState> = _uiState.asStateFlow()

    private var fetchJob: Job? = null

    fun loadApps() {
        if (_uiState.value.apps.isNotEmpty() || fetchJob?.isActive == true) {
            return
        }

        fetchJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = "") }

            try {
                val appList = repository.loadApps()

                _uiState.update { state ->
                    state.copy(
                        apps = appList,
                        filteredApps = filterApps(appList, state.searchQuery)
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(error = e.localizedMessage ?: "Failed to load apps")
                }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                filteredApps = filterApps(state.apps, query)
            )
        }
    }

    private fun filterApps(apps: List<AppItem>, query: String): List<AppItem> {
        return if (query.isBlank()) {
            apps
        } else {
            apps.filter { it.name.contains(query, ignoreCase = true) }
        }
    }
}
