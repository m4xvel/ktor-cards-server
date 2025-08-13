package com.example.com.example.domain.repository

import com.example.com.example.data.model.UserModel

interface UserRepository {

    suspend fun getUserByLogin(login: String): UserModel?

    suspend fun insertUser(userModel: UserModel)

}