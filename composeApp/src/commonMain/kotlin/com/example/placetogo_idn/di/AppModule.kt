package com.example.placetogo_idn.di

import com.example.placetogo_idn.data.local.db.PlaceToGoDatabase
import com.example.placetogo_idn.data.local.settings.AppSettings
import com.example.placetogo_idn.data.local.settings.AppSettingsImpl
import com.example.placetogo_idn.data.local.db.DatabaseDriverFactory
import com.example.placetogo_idn.data.repository.BookmarkRepositoryImpl
import com.example.placetogo_idn.data.repository.PlaceRepositoryImpl
import com.example.placetogo_idn.data.repository.ProvinceRepositoryImpl
import com.example.placetogo_idn.domain.repository.BookmarkRepository
import com.example.placetogo_idn.domain.repository.PlaceRepository
import com.example.placetogo_idn.domain.repository.ProvinceRepository
import com.example.placetogo_idn.domain.usecase.*
import com.example.placetogo_idn.presentation.viewmodel.*
import com.russhwolf.settings.Settings
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val databaseModule = module {
    single<PlaceToGoDatabase> {
        PlaceToGoDatabase(get<DatabaseDriverFactory>().createDriver())
    }
    single<AppSettings> { AppSettingsImpl(createAppSettings()) }
}

val repositoryModule = module {
    single<ProvinceRepository> { ProvinceRepositoryImpl(get()) }
    single<PlaceRepository> { PlaceRepositoryImpl(get()) }
    single<BookmarkRepository> { BookmarkRepositoryImpl(get()) }
}

val useCaseModule = module {
    factory { GetAllProvincesUseCase(get()) }
    factory { GetProvinceByIdUseCase(get()) }
    factory { GetPlacesByProvinceUseCase(get()) }
    factory { GetPopularPlacesUseCase(get()) }
    factory { GetSuggestedPlacesUseCase(get()) }
    factory { SearchPlacesUseCase(get()) }
    factory { GetSimilarPlacesUseCase(get()) }
    factory { GetPlaceByIdUseCase(get()) }
    factory { GetBookmarksUseCase(get()) }
    factory { ToggleBookmarkUseCase(get()) }
    factory { IsBookmarkedUseCase(get()) }
}

val viewModelModule = module {
    viewModel { HomeViewModel(get(), get(), get()) }
    viewModel { (provinceId: String, provinceName: String) ->
        PlaceListViewModel(provinceId, provinceName, get(), get())
    }
    viewModel { (placeId: String) ->
        PlaceDetailViewModel(placeId, get(), get(), get())
    }
    viewModel { SearchViewModel(get(), get()) }
    viewModel { BookmarkViewModel(get(), get()) }
    viewModel { ProfileViewModel(get()) }
}

val appModules = listOf(databaseModule, repositoryModule, useCaseModule, viewModelModule)
