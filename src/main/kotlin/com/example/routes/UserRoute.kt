package com.example.com.example.routes

import com.example.com.example.authentification.hashedWithSha256
import com.example.com.example.data.model.UserModel
import com.example.com.example.data.model.requests.RegisterRequest
import com.example.com.example.data.model.requests.SignRequest
import com.example.com.example.data.model.response.BaseResponse
import com.example.com.example.domain.usecase.UserUseCase
import com.example.com.example.utils.Constants
import io.ktor.http.*
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.principal
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoute(userUseCase: UserUseCase) {
    post("api/v1/signup") {
        val registerRequest = call.receiveNullable<RegisterRequest>() ?: kotlin.run {
            call.respond(HttpStatusCode.BadRequest, BaseResponse(false, Constants.Error.GENERAL))
            return@post
        }

        try {
            val user = UserModel(
                id = 0,
                email = registerRequest.email.trim().lowercase(),
                login = registerRequest.login.trim().lowercase(),
                password = registerRequest.password.trim().hashedWithSha256(),
                firstName = registerRequest.firstName.trim(),
                lastName = registerRequest.lastName.trim(),
            )

            userUseCase.createUser(user)
            call.respond(HttpStatusCode.OK, BaseResponse(true, userUseCase.generateToken(userModel = user)))
        } catch (e: Exception) {
            call.respond(HttpStatusCode.Conflict, BaseResponse(false, e.message ?: Constants.Error.GENERAL))
        }
    }

    post("api/v1/sign") {
        val signRequest = call.receiveNullable<SignRequest>() ?: kotlin.run {
            call.respond(HttpStatusCode.BadRequest, BaseResponse(false, Constants.Error.GENERAL))
            return@post
        }

        try {
            val user = userUseCase.findUserByLogin(signRequest.login.trim().lowercase())

            if (user?.login == signRequest.login || user?.password == signRequest.password.hashedWithSha256()) {
                call.respond(HttpStatusCode.OK, BaseResponse(true, userUseCase.generateToken(userModel = user)))
            } else {
                call.respond(HttpStatusCode.Conflict, BaseResponse(false, Constants.Error.WRONG_SIGN))
            }

        } catch (e: Exception) {
            call.respond(HttpStatusCode.Conflict, BaseResponse(false, e.message ?: Constants.Error.GENERAL))
        }
    }

    authenticate("jwt") {
        get("api/v1/get-user-info") {
            try {
                val user = call.principal<UserModel>()

                if(user != null) {
                    call.respond(HttpStatusCode.OK, user)
                } else {
                    call.respond(HttpStatusCode.Conflict, BaseResponse(false, Constants.Error.USER_NOT_FOUND))
                }

            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, BaseResponse(false, Constants.Error.GENERAL))
            }
        }
    }
}