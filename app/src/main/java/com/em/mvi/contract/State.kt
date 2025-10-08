package com.em.mvi.contract

import com.em.mvi.model.Item

sealed class UiState() {
    object Loading : UiState()
    data class Success(val items: List<Item>) : UiState()
    data class Error(val message: String) : UiState()
}