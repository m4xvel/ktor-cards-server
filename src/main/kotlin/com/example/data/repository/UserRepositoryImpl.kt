package com.example.com.example.data.repository

import com.example.com.example.data.model.UserModel
import com.example.com.example.data.model.gelStringByRole
import com.example.com.example.data.model.getRoleByString
import com.example.com.example.data.model.tables.UserTable
import com.example.com.example.domain.repository.UserRepository
import com.example.plugins.DatabaseFactory.dbQuery
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll

class UserRepositoryImpl: UserRepository {
    override suspend fun getUserByLogin(login: String): UserModel? {
       return dbQuery {
            UserTable.selectAll()
                .where { UserTable.login eq login }
                .map { roleToUser(row = it) }
                .singleOrNull()
        }
    }

    override suspend fun insertUser(userModel: UserModel) {
        dbQuery {
            UserTable.insert {
                it[email] = userModel.email
                it[login] =userModel.login
                it[password] =userModel.password
                it[firstName] =userModel.firstName
                it[lastName] =userModel.lastName
                it[role] =userModel.role.gelStringByRole()
                it[isActive] =userModel.isActive
            }
        }
    }

    private fun roleToUser(row: ResultRow?): UserModel? {
        if (row == null) {
            return null
        }
        return UserModel(
            id = row[UserTable.id],
            email = row[UserTable.email],
            login = row[UserTable.login],
            password = row[UserTable.password],
            firstName = row[UserTable.firstName],
            lastName = row[UserTable.lastName],
            role = row[UserTable.role].getRoleByString(),
            isActive = row[UserTable.isActive]
        )
    }
}