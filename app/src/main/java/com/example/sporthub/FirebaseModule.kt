
package com.example.sporthub.di

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.analytics.FirebaseAnalytics
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val firebaseModule = module {

    // Firebase Authentication
    single<FirebaseAuth> {
        FirebaseAuth.getInstance()
    }

    // Cloud Firestore
    single<FirebaseFirestore> {
        FirebaseFirestore.getInstance()
    }

    // Firebase Analytics
    single<FirebaseAnalytics> {
        FirebaseAnalytics.getInstance(androidContext())
    }
}
