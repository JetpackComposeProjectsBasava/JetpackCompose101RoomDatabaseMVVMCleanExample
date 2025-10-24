package com.example.jetpackcompose101roomdatabasemvvmcleanexample.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.model.UserModel
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.useCase.UserUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel@Inject constructor(private val useCases: UserUseCases) : ViewModel() {
    val users = useCases.getAllUsers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addOrUpdateUser(first: String, last: String, age: Int) {
        viewModelScope.launch {
            val existing = useCases.findUser(first, last)
            if (existing != null) {
                useCases.updateUser(existing.copy(age = age))
            } else {
                useCases.addUser(UserModel(firstName = first, lastName = last, age = age))
            }
        }
    }

    fun deleteUser(userModel: UserModel) {
        viewModelScope.launch { useCases.deleteUser(userModel) }
    }

    fun deleteAll() {
        viewModelScope.launch { useCases.deleteAllUsers() }
    }
}