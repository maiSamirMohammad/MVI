package com.em.mvi.contract

import com.em.mvi.model.Item

data class UiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: List<Item>? = null
)