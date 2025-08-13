package com.example.com.example.data.model

data class UserModel(
    val id: Int,
    val email: String,
    val login: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val role: RoleModel = RoleModel.CLIENT,
    val isActive: Boolean = false
)
