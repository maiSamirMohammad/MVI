package com.em.mvi.di

import com.em.mvi.repo.ItemsRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object ProvidesModules {
    @Provides
    fun provideItemsRepository(): ItemsRepositoryImpl {
         return ItemsRepositoryImpl()
    }
}