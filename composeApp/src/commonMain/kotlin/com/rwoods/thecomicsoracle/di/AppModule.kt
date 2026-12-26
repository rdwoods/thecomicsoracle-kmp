package com.rwoods.thecomicsoracle.di

import com.rwoods.thecomicsoracle.data.remote.ComicsOracleApi
import com.rwoods.thecomicsoracle.data.remote.createComicsOracleHttpClient
import com.rwoods.thecomicsoracle.data.repository.ComicsOracleRepository
import com.rwoods.thecomicsoracle.data.repository.ComicsOracleRepositoryImpl
import com.rwoods.thecomicsoracle.usecase.ComicsOracleCharacterDetailUseCase
import com.rwoods.thecomicsoracle.usecase.ComicsOracleHomeCharacterUseCase
import com.rwoods.thecomicsoracle.usecase.ComicsOracleVideoUseCase
import com.rwoods.thecomicsoracle.viewmodel.ComicsOracleCharacterDetailViewModel
import com.rwoods.thecomicsoracle.viewmodel.ComicsOracleHomeViewModel
import com.rwoods.thecomicsoracle.viewmodel.ComicsOracleVideoViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun appModule(enableNetworkLogging: Boolean = false): Module = module {
    single { createComicsOracleHttpClient(enableLogging = enableNetworkLogging) }
    single { ComicsOracleApi(httpClient = get(), appCheckTokenProvider = get()) }
    single<ComicsOracleRepository> { ComicsOracleRepositoryImpl(api = get()) }

    factory { ComicsOracleHomeCharacterUseCase(repository = get()) }
    factory { ComicsOracleVideoUseCase(repository = get()) }
    factory { ComicsOracleCharacterDetailUseCase(repository = get()) }

    viewModel { ComicsOracleHomeViewModel(characterUseCase = get(), videoUseCase = get()) }
    viewModel { ComicsOracleCharacterDetailViewModel(characterDetailUseCase = get()) }
    viewModel { ComicsOracleVideoViewModel(videoUseCase = get()) }
}
