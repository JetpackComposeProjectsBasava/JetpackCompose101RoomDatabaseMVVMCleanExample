package com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.dao.UserDao
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.model.User

@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class UserRoomDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}