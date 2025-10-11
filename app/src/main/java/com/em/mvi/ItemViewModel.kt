package com.em.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.em.mvi.contract.ItemsIntent
import com.em.mvi.contract.UiState
import com.em.mvi.repo.ItemsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemsViewModel @Inject constructor(
    private val repo: ItemsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(UiState(isLoading = true))
    val uiState: StateFlow<UiState> = _uiState

    fun processIntent(intent: ItemsIntent) {
        viewModelScope.launch {
            when (intent) {
                ItemsIntent.Load, ItemsIntent.Refresh -> loadItems()
            }
        }
    }

    private suspend fun loadItems() {
        _uiState.update { it.copy(isLoading = true) }
        try {
            val items = repo.fetchItems()
            _uiState.update { it.copy(isLoading = false, success = items, error = null) }
        } catch (t: Throwable) {
            _uiState.update { it.copy(error = t.message, isLoading = false, success = emptyList()) }
        }
    }
}