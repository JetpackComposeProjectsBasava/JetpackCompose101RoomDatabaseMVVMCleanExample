package com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.repository

import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.model.UserModel
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun insertUser(userModel: UserModel)
    suspend fun deleteUser(userModel: UserModel)
    suspend fun findUserByName(firstName: String, lastName: String): UserModel?
    suspend fun updateUser(userModel: UserModel)
    fun getAllUsers(): Flow<List<UserModel>>
    suspend fun deleteAllUsers()
}