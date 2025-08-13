package com.example.com.example.plugins

import com.example.com.example.domain.usecase.UserUseCase
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*

fun Application.configureSecurity(userUseCase: UserUseCase) {
    authentication {
        jwt("jwt") {
            verifier(userUseCase.   getJWTVerified())
            realm = "Cards server"
            validate {
                val payload = it.payload
                val login = payload.getClaim("login").asString()
                val email = userUseCase.findUserByLogin(login)
                email
            }
        }
    }
}