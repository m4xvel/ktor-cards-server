package com.example.com.example

import com.example.com.example.plugins.configureMonitoring
import com.example.com.example.plugins.configureSecurity
import com.example.com.example.plugins.configureSerialization
import com.example.plugins.DatabaseFactory.initializationDatabase
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    initializationDatabase()
    configureMonitoring()
    configureSerialization()
    configureSecurity()
}
