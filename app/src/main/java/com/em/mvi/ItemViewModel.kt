package com.em.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.em.mvi.contract.ItemsIntent
import com.em.mvi.contract.UiState
import com.em.mvi.repo.ItemsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemsViewModel @Inject constructor(
    private val repo: ItemsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState

    private val intentState = MutableSharedFlow<ItemsIntent>()

    init {
        processIntents()
    }

    fun sendIntent(intent: ItemsIntent) {
        viewModelScope.launch {
            intentState.emit(intent)
        }
    }

    private fun processIntents() {
        viewModelScope.launch {
            intentState.collect { intent ->
                when (intent) {
                    ItemsIntent.Load, ItemsIntent.Refresh -> loadItems()
                }
            }
        }
    }

    private suspend fun loadItems() {
        _uiState.emit(UiState.Loading)
        try {
            val items = repo.fetchItems()
            _uiState.emit(UiState.Success(items))
        } catch (t: Throwable) {
            _uiState.emit(UiState.Error(t.message ?: "error"))
        }
    }

}