package com.example.jetpackcompose101roomdatabasemvvmcleanexample.di

import android.app.Application
import androidx.room.Room
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.database.UserRoomDatabase
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.dao.UserDao
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.repository.UserRepositoryImpl
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.repository.UserRepository
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.useCase.UserUseCases
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.useCase.GetAllUsersUseCase
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.useCase.AddUserUseCase
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.useCase.UpdateUserUseCase
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.useCase.DeleteUserUseCase
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.useCase.DeleteAllUsersUseCase
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.domain.useCase.FindUserUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    /** DOMAIN LAYER **/
    @Provides
    @Singleton
    fun provideUserUseCases(repository: UserRepository) = UserUseCases(
        getAllUsers = GetAllUsersUseCase(repository),
        addUser = AddUserUseCase(repository),
        updateUser = UpdateUserUseCase(repository),
        deleteUser = DeleteUserUseCase(repository),
        deleteAllUsers = DeleteAllUsersUseCase(repository),
        findUser = FindUserUseCase(repository)
    )

    /** DATA LAYER **/
    @Provides
    @Singleton
    fun provideUserDao(userRoomDatabase: UserRoomDatabase) = userRoomDatabase.userDao()

    @Provides
    @Singleton
    fun provideRoomDatabase(app: Application): UserRoomDatabase =
        Room.databaseBuilder(app, UserRoomDatabase::class.java, "user_database")
            .fallbackToDestructiveMigration(false)
            .build()

    @Provides
    @Singleton
    fun provideUserRepository(userDao: UserDao): UserRepository = UserRepositoryImpl(userDao)
    /** class UserRepositoryImpl(private val userDao: UserDao) : UserRepository */
}