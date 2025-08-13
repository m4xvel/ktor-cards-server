package com.example.com.example.domain.repository

import com.example.com.example.data.model.CardModel

interface CardRepository {

    suspend fun addCard(card: CardModel)

    suspend fun  getAllCard(): List<CardModel>

    suspend fun updateCard(card: CardModel, ownerId: Int)

    suspend fun  deleteCard(cardId: Int)

}