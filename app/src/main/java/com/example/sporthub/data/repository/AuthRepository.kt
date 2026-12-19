
package com.example.sporthub.domain.repository


import com.google.firebase.auth.FirebaseUser

interface AuthRepository {

    fun currentUser(): FirebaseUser?

    suspend fun register(
        email: String,
        password: String
    ): Result<FirebaseUser>

    suspend fun login(
        email: String,
        password: String
    ): Result<FirebaseUser>

    fun logout()
}
