package com.example.com.example.domain.usecase

import com.example.com.example.data.model.CardModel
import com.example.com.example.domain.repository.CardRepository

class CardUseCase(
    private val cardRepository: CardRepository
) {

    suspend fun addCard(card: CardModel) {
        cardRepository.addCard(card = card)
    }

    suspend fun getAllCard(): List<CardModel> {
        return cardRepository.getAllCard()
    }

    suspend fun updateCard (card: CardModel, ownerId: Int) {
        cardRepository.updateCard(card = card, ownerId = ownerId)
    }

    suspend fun deleteCard(cardId: Int) {
         cardRepository.deleteCard(cardId)
    }

}