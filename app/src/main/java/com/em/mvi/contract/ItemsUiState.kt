package com.em.mvi.contract

import com.em.mvi.model.Item

data class ItemsUiState(
    val isLoading: Boolean = false,
    val items: List<Item> = emptyList(),
    val error: String? = null
)