package com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.jetpackcompose101roomdatabasemvvmcleanexample.data.model.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Delete
    suspend fun deleteUser(user: User)

    @Query("SELECT * FROM user_table WHERE firstName = :firstName AND lastName = :lastName LIMIT 1")
    suspend fun findUserByName(firstName: String?, lastName: String?): User?

    // Alternatively, to just check for existence:
    @Query("SELECT COUNT(*) FROM user_table WHERE firstName = :firstName AND lastName = :lastName")
    fun countUsersByName(firstName: String?, lastName: String?): Int

    @Update
    suspend fun updateUser(user: User)

    @Query("SELECT * FROM user_table ORDER BY id DESC")
    fun getAllUsers(): Flow<List<User>>

    @Query("DELETE FROM user_table")
    suspend fun deleteAllUsers()
}