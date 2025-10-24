package com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.dao.UserDao
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.model.User

@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class UserRoomDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    companion object {
        @Volatile
        private var instance: UserRoomDatabase? = null
        fun getDatabase(context: Context): UserRoomDatabase {
            if (instance == null) {
                synchronized(this) {
                    Room.databaseBuilder(
                        context = context.applicationContext,
                        klass = UserRoomDatabase::class.java,
                        name = "user_database"
                    ).build().also {
                        instance = it
                    }
                }
                return instance as UserRoomDatabase
            } else {
                return instance as UserRoomDatabase
            }
        }
    }
}