package com.example.com.example.authentification

import com.auth0.jwt.JWT
import com.auth0.jwt.JWTVerifier
import com.auth0.jwt.algorithms.Algorithm
import com.example.com.example.data.model.UserModel
import java.time.LocalDateTime
import java.time.ZoneOffset

class JwtService {

    private val issuer = "http://localhost:8080"
    private val secret = "secret"
    private val algorithm = Algorithm.HMAC256(secret)

    val jwtVerifier: JWTVerifier = JWT
        .require(algorithm)
        .withIssuer(secret)
        .build()

    fun generateToken(user: UserModel): String {
        return JWT.create()
            .withIssuer(issuer)
            .withClaim("username", user.login)
            .withExpiresAt(LocalDateTime.now().plusDays(1).toInstant(ZoneOffset.UTC))
            .sign(algorithm)
    }

    fun getVerified(): JWTVerifier = jwtVerifier
}