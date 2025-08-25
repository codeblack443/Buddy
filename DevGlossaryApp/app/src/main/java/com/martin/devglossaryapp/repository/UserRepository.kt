package com.martin.devglossaryapp.repository

import com.martin.devglossaryapp.glossary.data.UserDao
import com.martin.devglossaryapp.model.User


class UserRepository(private val userDao: UserDao) {
    suspend fun registerUser(user: User) {
        userDao.registerUser(user)
    }

    suspend fun loginUser(email: String, password: String): User? {
        return userDao.loginUser(email, password)
    }
}