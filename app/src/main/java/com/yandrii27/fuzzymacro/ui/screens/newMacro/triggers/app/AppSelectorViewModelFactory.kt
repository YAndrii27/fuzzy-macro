package com.yandrii27.fuzzymacro.ui.screens.newMacro.triggers.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.yandrii27.fuzzymacro.data.repository.AppSelectorRepository

class AppSelectorViewModelFactory(
    private val repository: AppSelectorRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(AppSelectorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AppSelectorViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}