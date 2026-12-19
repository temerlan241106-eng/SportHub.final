
package com.example.sporthub.di

import com.example.sporthub.data.remote.SportApi
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import org.koin.dsl.module

val networkModule = module {


    single {
        OkHttpClient.Builder()
            .build()
    }


    single {
        Retrofit.Builder()
            .baseUrl("https://www.thesportsdb.com/api/v1/json/123/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }


    single<SportApi> {
        get<Retrofit>().create(SportApi::class.java)
    }
}
