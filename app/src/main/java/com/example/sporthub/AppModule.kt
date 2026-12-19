
package com.example.sporthub.di

import com.example.sporthub.data.repository.AthleteRepositoryImpl
import com.example.sporthub.data.repository.AuthRepositoryImpl
import com.example.sporthub.data.repository.FirestoreRepository
import com.example.sporthub.domain.repository.AthleteRepository
import com.example.sporthub.domain.repository.AuthRepository
import com.example.sporthub.viewmodel.AuthViewModel
import com.example.sporthub.viewmodel.AthletesViewModel
import com.example.sporthub.viewmodel.AthleteDetailViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single<AthleteRepository> {
        AthleteRepositoryImpl(get())
    }

    single<AuthRepository> {
        AuthRepositoryImpl(get())
    }

    single {
        FirestoreRepository(get())
    }

    viewModel {
        AuthViewModel(
            repository = get(),
            firestoreRepository = get(),
            analytics = get()
        )
    }

    viewModel {
        AthletesViewModel(get())
    }

    viewModel { (athleteId: Int) ->
        AthleteDetailViewModel(athleteId, get())
    }
}
