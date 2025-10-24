package com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.repository

import com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.dao.UserDao
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.model.User
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.model.UserModel
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepositoryImpl(private val userDao: UserDao) : UserRepository {
    override suspend fun insertUser(userModel: UserModel) {
        userDao.insertUser(userModel.toUser())
    }

    override suspend fun deleteUser(userModel: UserModel) {
        userDao.deleteUser(userModel.toUser())
    }

    override suspend fun findUserByName(firstName: String, lastName: String): UserModel? {
        return userDao.findUserByName(firstName, lastName)?.toUserModel()
    }

    override suspend fun updateUser(userModel: UserModel) {
        userDao.updateUser(userModel.toUser())
    }

    override fun getAllUsers(): Flow<List<UserModel>> {
        return userDao.getAllUsers().map {
            entities -> entities.map {
                UserModel(it.id, it.firstName, it.lastName, it.age)
            }
        }
    }

    override suspend fun deleteAllUsers() {
        userDao.deleteAllUsers()
    }
}

fun UserModel.toUser() = User(id = this.id, firstName = this.firstName, lastName = this.lastName, age = this.age)
fun User.toUserModel() = UserModel(id = this.id, firstName = this.firstName, lastName = this.lastName, age = this.age)

/**
fun UserModel.toUser(): User {
    return User(id = this.id, firstName = this.firstName, lastName = this.lastName, age = this.age)
}

fun User.toUserModel(): UserModel {
    return UserModel(id = this.id, firstName = this.firstName, lastName = this.lastName, age = this.age)
}
*/