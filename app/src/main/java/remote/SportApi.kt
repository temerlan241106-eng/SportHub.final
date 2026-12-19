package com.example.sporthub.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface SportApi {

    @GET("searchplayers.php")
    suspend fun searchPlayers(
        @Query("p") name: String
    ): AthleteResponse

}
