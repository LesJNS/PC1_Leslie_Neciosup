package com.example.pc1_leslie_neciosup.data.remote

import com.example.pc1_leslie_neciosup.data.remote.model.DeckResponse
import com.example.pc1_leslie_neciosup.data.remote.model.DrawResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DeckApi {

    @GET("api/deck/new/shuffle/")
    suspend fun createDeck(
        @Query("deck_count") deckCount: Int = 1
    ): DeckResponse

    @GET("api/deck/{deck_id}/draw/")
    suspend fun drawCards(
        @Path("deck_id") deckId: String,
        @Query("count") count: Int
    ): DrawResponse
}
