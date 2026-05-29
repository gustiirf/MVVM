package com.example.mvvm.repository

import com.example.mvvm.data.UserDao
import com.example.mvvm.data.UserEntity

class UserRepository(private val userDao: UserDao) {
    fun login(username: String, passwordHash: String): UserEntity? {
        return userDao.login(username, passwordHash)
    }

    fun insertDummyUser(user: UserEntity) {
        val existingUser = userDao.findByUsername(user.username)
        if (existingUser == null) {
            userDao.insertUser(user)
        }
    }
}