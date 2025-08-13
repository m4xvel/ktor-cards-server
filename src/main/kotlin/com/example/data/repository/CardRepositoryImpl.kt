package com.example.com.example.data.repository

import com.example.com.example.data.model.CardModel
import com.example.com.example.data.model.tables.CardTable
import com.example.com.example.domain.repository.CardRepository
import com.example.plugins.DatabaseFactory.dbQuery
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.and
import org.jetbrains.exposed.sql.deleteAll
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.update

class CardRepositoryImpl: CardRepository {

    override suspend fun addCard(card: CardModel) {
        dbQuery {
            CardTable.insert {
                it[owner] = card.owner
                it[cardTitle] = card.cardTitle
                it[cardDescription] = card.cardDescription
                it[cardDate] = card.cardDate
                it[isVerified] = card.isVerified
            }
        }
    }

    override suspend fun getAllCard(): List<CardModel> {
        return dbQuery {
            CardTable.selectAll()
                .mapNotNull { roleToCard(row = it) }
        }
    }

    override suspend fun updateCard(card: CardModel, ownerId: Int) {
        dbQuery {
            CardTable.update(
                where = {
                    CardTable.owner.eq(ownerId) and CardTable.id.eq(card.id)
                }
            ) {
                it[owner] = ownerId
                it[cardTitle] = card.cardTitle
                it[cardDescription] = card.cardDescription
                it[cardDate] = card.cardDate
                it[isVerified] = card.isVerified
            }
        }
    }

    override suspend fun deleteCard(cardId: Int) {
        dbQuery {
            CardTable.deleteWhere {
                CardTable.id.eq(cardId)
            }
        }
    }

    private fun roleToCard(row: ResultRow?): CardModel? {
        if (row == null) {
            return null
        }
        return CardModel(
            id = row[CardTable.id],
            owner = row[CardTable.owner],
            cardTitle = row[CardTable.cardTitle],
            cardDescription = row[CardTable.cardDescription],
            cardDate = row[CardTable.cardDate],
            isVerified = row[CardTable.isVerified]
        )
    }

}