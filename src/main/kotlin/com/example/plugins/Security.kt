package com.example.com.example.plugins

import com.example.com.example.authentification.JwtService
import com.example.com.example.data.repository.UserRepositoryImpl
import com.example.com.example.domain.usecase.UserUseCase
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*

fun Application.configureSecurity() {
    val jwtService = JwtService()
    val repository = UserRepositoryImpl()
    val userUseCase = UserUseCase(repository, jwtService)

    authentication {
        jwt("jwt") {
            verifier(jwtService.getVerified())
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