package com.em.mvi.contract

sealed class ItemsIntent {
    object Load : ItemsIntent()
    object Refresh : ItemsIntent()
}