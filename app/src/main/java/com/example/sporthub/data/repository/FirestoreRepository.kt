
package com.example.sporthub.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class FirestoreRepository(
    private val firestore: FirebaseFirestore
) {
    suspend fun saveUserData(
        userId: String,
        name: String
    ) {
        firestore.collection("users")
            .document(userId)
            .set(mapOf("name" to name))
            .await()
    }

    suspend fun getUserData(userId: String): Map<String, Any>? {
        val document = firestore.collection("users")
            .document(userId)
            .get()
            .await()

        return document.data
    }

    fun observeUserData(userId: String): Flow<Map<String, Any>?> =
        callbackFlow {
            val listener = firestore.collection("users")
                .document(userId)
                .addSnapshotListener { snapshot, error ->
                    if (error != null) {
                        close(error)
                        return@addSnapshotListener
                    }

                    trySend(snapshot?.data)
                }

            awaitClose {
                listener.remove()
            }
        }
}
