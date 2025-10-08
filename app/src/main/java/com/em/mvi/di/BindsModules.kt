package com.em.mvi.di

import com.em.mvi.repo.ItemsRepositoryImpl
import com.em.mvi.repo.ItemsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class BindsModules {
    @Binds
    abstract fun bindItemsRepository(impl: ItemsRepositoryImpl): ItemsRepository
}