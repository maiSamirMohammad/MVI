package com.em.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.em.mvi.contract.ItemsIntent
import com.em.mvi.contract.ItemsUiState
import com.em.mvi.contract.UiEvent
import com.em.mvi.repo.ItemsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemsViewModel @Inject constructor(
    private val repo: ItemsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ItemsUiState())
    val uiState: StateFlow<ItemsUiState> = _uiState

    private val _event = MutableSharedFlow<UiEvent>()
    val event: SharedFlow<UiEvent> = _event

    private val intent = MutableSharedFlow<ItemsIntent>()

    init {
        processIntents()
        sendIntent(ItemsIntent.Load)
    }

    fun sendIntent(newIntent: ItemsIntent) {
        viewModelScope.launch {
            intent.emit(newIntent)
        }
    }

    private fun processIntents() {
        viewModelScope.launch {
            intent.collect { intent ->
                when (intent) {
                    ItemsIntent.Load, ItemsIntent.Refresh -> loadItems()
                    is ItemsIntent.ClickItem -> {
                        _event.emit(UiEvent.ShowToast("Clicked ${intent.id}"))
                    }
                }
            }
        }
    }

    private suspend fun loadItems() {
        _uiState.update { it.copy(isLoading = true, error = null) }
        try {
            val items = repo.fetchItems()
            _uiState.update { it.copy(isLoading = false, items = items, error = null) }
        } catch (t: Throwable) {
            _uiState.update { it.copy(isLoading = false, error = t.message ?: "Unknown error") }
            _event.emit(UiEvent.ShowToast("Failed to load: ${t.message}"))
        }
    }
}