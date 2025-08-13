package com.example.com.example.data.model.requests

import com.example.com.example.data.model.RoleModel
import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequest(
    val email: String,
    val login: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val role: RoleModel = RoleModel.CLIENT,
    val isActive: Boolean = false
)
