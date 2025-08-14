package com.example.com.example.utils

class Constants {

    object Role {
        const val ADMIN = "admin"
        const val MODERATOR = "moderator"
        const val CLIENT = "client"
    }

    object Error {
        const val GENERAL = "Oh, something went wrong!"
        const val WRONG_SIGN = "Incorrect login or password!"
        const val MISSING_FIELDS = "Missing some fields!"
        const val USER_NOT_FOUND = "User not found!"
    }

    object Success {
        const val CARD_ADDED_SUCCESSFULLY = "Card added successfully!"
        const val CARD_ADDED_UPDATE = "Card updated successfully!"
        const val CARD_ADDED_DELETED = "Card deleted successfully!"
    }

    object Value {
        const val ID = "id"
    }
}