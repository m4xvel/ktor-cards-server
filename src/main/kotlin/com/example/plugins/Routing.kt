package com.example.com.example.plugins

import com.example.com.example.domain.usecase.CardUseCase
import com.example.com.example.domain.usecase.UserUseCase
import com.example.com.example.routes.cardRoute
import com.example.com.example.routes.userRoute
import io.ktor.server.application.*
import io.ktor.server.routing.routing

fun Application.configureRouting(userUseCase: UserUseCase, cardUseCase: CardUseCase) {
    routing {
        userRoute(userUseCase = userUseCase)
        cardRoute(cardUseCase = cardUseCase)
    }
}