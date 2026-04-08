package com.example.retrofitwithmvvmandroom.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [QuotesEntity::class], version = 1, exportSchema = false)
abstract class QuotesDatabase : RoomDatabase() {

    abstract fun quotesDao(): QuotesDAO

    companion object {

        @Volatile
        private var Instance: QuotesDatabase? = null

        fun getDatabase(context: Context): QuotesDatabase {
            if (Instance == null) {
                Instance = Room.databaseBuilder<QuotesDatabase>(
                    context.applicationContext,
                    QuotesDatabase::class.java,
                    "quotesDB"
                )
                    .build()
            }
            return Instance!!
        }

    }


}