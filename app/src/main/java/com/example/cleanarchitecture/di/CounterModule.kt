package com.example.cleanarchitecture.di

import com.example.cleanarchitecture.data.data_source.CountDataSource
import com.example.cleanarchitecture.data.repository.CountRepositoryImpl
import com.example.cleanarchitecture.domain.repository.CountRepository
import com.example.cleanarchitecture.domain.usecase.DecrementUseCase
import com.example.cleanarchitecture.domain.usecase.GetCountUseCase
import com.example.cleanarchitecture.domain.usecase.IncrementUseCase
import com.example.cleanarchitecture.domain.usecase.ResetUseCase
import com.example.cleanarchitecture.presentation.MainViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.module.Module
import org.koin.dsl.module

val appModule: List<Module> get() = listOf(dataModule, domainModule, presentationModule)

val dataModule = module {
    single { CountDataSource() }
    single<CountRepository> { CountRepositoryImpl(countApi = get()) }

}
val domainModule = module {
    factory { IncrementUseCase(repository = get()) }
    factory { DecrementUseCase(repository = get()) }
    factory { ResetUseCase(repository = get()) }
    factory { GetCountUseCase(repository = get()) }

}
val presentationModule = module {
    viewModel {
        MainViewModel(
            incrementUseCase = get(),
            decrementUseCase = get(),
            resetUseCase = get(),
            getCountUseCase = get()
        )
    }

}