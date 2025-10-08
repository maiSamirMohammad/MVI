package com.em.mvi.repo

import com.em.mvi.model.Item

interface ItemsRepository {
    suspend fun fetchItems(): List<Item>
}