package com.em.mvi.contract

sealed class UiEvent {
    data class ShowToast(val message: String):UiEvent()
}