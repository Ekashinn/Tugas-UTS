package com.example.tugasuts





import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface UserDao {

    // Fungsi untuk memasukkan data.
    // suspend membuatnya berjalan secara asinkron (Coroutines)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUser(user: UserEntity)

    @Update
    suspend fun update(user: UserEntity)

    @Query("SELECT * FROM users WHERE username = :username AND password = :password LIMIT 1")
    suspend fun getUserByUsernameAndPassword(username: String, password: String): UserEntity?

    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getUserById(userId: Int): UserEntity?

    // Contoh: mendapatkan semua data
    @Query("SELECT * FROM users ORDER BY id DESC")
    fun getAllUsers(): List<UserEntity>
}