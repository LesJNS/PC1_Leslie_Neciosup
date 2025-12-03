package com.example.pc1_leslie_neciosup.data.remote.model

data class DrawResponse(
    val success: Boolean,
    val deck_id: String,
    val remaining: Int,
    val cards: List<Card>
)
