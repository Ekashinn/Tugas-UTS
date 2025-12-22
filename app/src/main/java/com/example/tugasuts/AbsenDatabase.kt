package com.example.tugasuts

import android.content.Context
import androidx.room.Database

import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [
    UserEntity::class,
    AttendanceEntity::class  // <-- TAMBAHKAN INI
    ], version = 2,  // <-- VERSI 2
    exportSchema = false)

abstract class AbsenDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun attendanceDao(): AttendanceDao // <-- TAMBAHKAN INI

    companion object {
        @Volatile
        private var INSTANCE: AbsenDatabase? = null

        fun getDatabase(context: Context): AbsenDatabase {

            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AbsenDatabase::class.java,
                    "aplikasiabsen" // NAMA DATABASE SQLITE YANG ANDA MINTA
                ).addMigrations(MIGRATION_1_2) // <--- RUBAH KE MIGRATION_2_3
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}