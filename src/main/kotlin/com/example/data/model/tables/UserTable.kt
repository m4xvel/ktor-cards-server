package com.example.com.example.data.model.tables

import org.jetbrains.exposed.sql.Column
import org.jetbrains.exposed.sql.Table

object UserTable: Table("user_table") {
    val id: Column<Int> = integer("id").autoIncrement()
    val email: Column<String> = varchar("email", 50).uniqueIndex()
    val login: Column<String> = varchar("login", 50).uniqueIndex()
    val password: Column<String> = varchar("password", 100)
    val firstName: Column<String> = varchar("firstName", 20)
    val lastName: Column<String> = varchar("lastName", 20)
    val role: Column<String> = varchar("user_role", 20)
    val isActive: Column<Boolean> = bool("is_active")

    override val primaryKey: PrimaryKey = PrimaryKey(id)

}