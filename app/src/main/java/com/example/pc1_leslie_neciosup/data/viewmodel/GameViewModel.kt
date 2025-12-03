package com.example.pc1_leslie_neciosup.data.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pc1_leslie_neciosup.data.remote.RetrofitInstance
import com.example.pc1_leslie_neciosup.data.remote.model.Card
import kotlinx.coroutines.launch
import kotlin.random.Random

class GameViewModel : ViewModel() {

    // State for the deck ID
    private var deckId: String = ""

    // Exposed states for the UI
    var userCards by mutableStateOf<List<Card>>(emptyList())
        private set
    
    var userScore by mutableIntStateOf(0)
        private set
    
    // Random machine score generated once per game session
    var machineScore by mutableIntStateOf(Random.nextInt(16, 22))
        private set
        
    var isLoading by mutableStateOf(false)
        private set

    fun startGame(cardCount: Int) {
        viewModelScope.launch {
            isLoading = true
            try {
                // 1. Create Deck
                val deckResponse = RetrofitInstance.api.createDeck()
                deckId = deckResponse.deck_id

                // 2. Draw Cards
                val drawResponse = RetrofitInstance.api.drawCards(deckId, cardCount)
                userCards = drawResponse.cards
                
                // 3. Calculate Score
                userScore = calculateScore(userCards)
                
                // Reset machine score for a new game if needed
                machineScore = Random.nextInt(16, 22)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                isLoading = false
            }
        }
    }

    private fun calculateScore(cards: List<Card>): Int {
        var score = 0
        var aces = 0
        
        cards.forEach { card ->
            val value = when (card.value) {
                "ACE" -> {
                    aces++
                    11
                }
                "KING", "QUEEN", "JACK" -> 10
                else -> card.value.toIntOrNull() ?: 0
            }
            score += value
        }
        
        // Adjust for Aces if score > 21 (optional blackjack rule, but "simple" rules usually imply this)
        // The user prompt says "A = 11" strictly? 
        // "Reglas: A = 11". It does NOT mention A=1 if bust. 
        // I will stick to strict A=11 as per prompt instructions.
        
        return score
    }

    fun determineWinner(): String =
        when {
            userScore > 21 -> "Pierdes (te pasaste)."
            machineScore > 21 -> "Ganas (la máquina se pasó)."
            userScore > machineScore -> "¡Ganaste!"
            userScore < machineScore -> "Perdiste"
            else -> "Empate"
        }
}
