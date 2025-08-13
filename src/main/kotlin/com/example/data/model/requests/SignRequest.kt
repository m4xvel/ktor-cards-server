package com.example.com.example.data.model.requests

import kotlinx.serialization.Serializable

@Serializable
data class SignRequest(
    val login: String,
    val password: String
)