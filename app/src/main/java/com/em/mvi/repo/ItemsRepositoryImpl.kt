package com.em.mvi.repo

import com.em.mvi.model.Item
import kotlinx.coroutines.delay
import java.io.IOException

class ItemsRepositoryImpl : ItemsRepository {
    private val rnd = java.util.Random()
    override suspend fun fetchItems(): List<Item> {
        delay(1_000)
        if (rnd.nextInt(100) == 0) throw IOException("Network error")
        return (1..10).map { Item(it, "Item #$it") }
    }
}