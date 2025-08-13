package com.example.com.example.domain.usecase

import com.auth0.jwt.JWTVerifier
import com.example.com.example.authentification.JwtService
import com.example.com.example.data.model.UserModel
import com.example.com.example.domain.repository.UserRepository

class UserUseCase(
    private val userRepository: UserRepository,
    private  val jwtService: JwtService
) {

    suspend fun createUser(userModel: UserModel) = userRepository.insertUser(userModel = userModel)

    suspend fun findUserByLogin(login: String) = userRepository.getUserByLogin(login = login)

    fun generateToken(userModel: UserModel): String = jwtService.generateToken(user = userModel)

    fun getJWTVerified(): JWTVerifier = jwtService.getVerified()

}