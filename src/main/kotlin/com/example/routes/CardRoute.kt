package com.example.com.example.routes

import com.example.com.example.data.model.CardModel
import com.example.com.example.data.model.UserModel
import com.example.com.example.data.model.requests.AddCardRequest
import com.example.com.example.data.model.response.BaseResponse
import com.example.com.example.domain.usecase.CardUseCase
import com.example.com.example.utils.Constants
import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.cardRoute(cardUseCase: CardUseCase) {

    authenticate("jwt") {

        get("api/v1/get-all-cards") {
            try {
                val cards = cardUseCase.getAllCard()
                call.respond(HttpStatusCode.OK, cards)
            } catch (e: Exception) {
                call.respond(HttpStatusCode.Conflict, BaseResponse(false, e.message ?: Constants.Error.GENERAL))
            }
        }

        post("api/v1/create-card") {
            val cardRequest = call.receiveNullable<AddCardRequest>() ?: kotlin.run {
                call.respond(HttpStatusCode.BadRequest, BaseResponse(false, Constants.Error.GENERAL))
                return@post
            }

            try {
                val card = CardModel(
                    id = 0,
                    owner = call.principal<UserModel>()!!.id,
                    cardTitle = cardRequest.cardTitle,
                    cardDescription = cardRequest.cardDescription,
                    cardDate = cardRequest.cardDate,
                    isVerified = cardRequest.isVerified
                )

                cardUseCase.addCard(card = card)
                call.respond(HttpStatusCode.OK, BaseResponse(true, Constants.Success.CARD_ADDED_SUCCESSFULLY))
            } catch (e: Exception) {
                call.respond(HttpStatusCode.Conflict, BaseResponse(false, e.message ?: Constants.Error.GENERAL))
            }
        }

        post("api/v1/update-card") {
            val cardRequest = call.receiveNullable<AddCardRequest>() ?: kotlin.run {
                call.respond(HttpStatusCode.BadRequest, BaseResponse(false, Constants.Error.MISSING_FIELDS))
                return@post
            }

            try {
                val ownerId = call.principal<UserModel>()!!.id
                val card = CardModel(
                    id = cardRequest.id ?: throw Exception(),
                    owner = ownerId,
                    cardTitle = cardRequest.cardTitle,
                    cardDescription = cardRequest.cardDescription,
                    cardDate = cardRequest.cardDate,
                    isVerified = cardRequest.isVerified
                )

                cardUseCase.updateCard(card = card, ownerId = ownerId)
                call.respond(HttpStatusCode.OK, BaseResponse(true, Constants.Success.CARD_ADDED_UPDATE))
            } catch (e: Exception) {
                call.respond(HttpStatusCode.Conflict, BaseResponse(false, e.message ?: Constants.Error.GENERAL))
            }
        }

        delete("api/v1/delete-card") {
            val cardRequest = call.request.queryParameters[Constants.Value.ID]?.toInt() ?: kotlin.run {
                call.respond(HttpStatusCode.BadRequest, BaseResponse(false, Constants.Error.MISSING_FIELDS))
                return@delete
            }

            try {
                cardUseCase.deleteCard(cardId = cardRequest)
                call.respond(HttpStatusCode.OK, BaseResponse(true, Constants.Success.CARD_ADDED_DELETED))
            } catch (e: Exception) {
                call.respond(HttpStatusCode.Conflict, BaseResponse(false, e.message ?: Constants.Error.GENERAL))
            }
        }
    }

}