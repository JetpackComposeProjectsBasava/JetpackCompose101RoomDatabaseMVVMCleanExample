package com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.useCase

import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.model.UserModel
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow

data class UserUseCases(
    val getAllUsers: GetAllUsersUseCase,
    val addUser: AddUserUseCase,
    val updateUser: UpdateUserUseCase,
    val deleteUser: DeleteUserUseCase,
    val deleteAllUsers: DeleteAllUsersUseCase,
    val findUser: FindUserUseCase
)

class AddUserUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(userModel: UserModel) = repository.insertUser(userModel)
}

class DeleteUserUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(userModel: UserModel) = repository.deleteUser(userModel)
}

class FindUserUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(first: String, last: String): UserModel? =
        repository.findUserByName(first, last)
}

class UpdateUserUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(userModel: UserModel) = repository.updateUser(userModel)
}

class GetAllUsersUseCase(private val repository: UserRepository) {
    operator fun invoke(): Flow<List<UserModel>> = repository.getAllUsers()
}

class DeleteAllUsersUseCase(private val repository: UserRepository) {
    suspend operator fun invoke() = repository.deleteAllUsers()
}