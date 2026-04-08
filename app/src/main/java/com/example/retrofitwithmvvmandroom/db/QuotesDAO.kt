package com.example.retrofitwithmvvmandroom.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface QuotesDAO {

    @Insert
    suspend fun insertQuotes(quotes: List<QuotesEntity>)

    @Delete
    suspend fun deleteQuote(quote: QuotesEntity)

    @Update
    suspend fun updateQuote(quote: QuotesEntity)

    @Query("SELECT * FROM quotes")
    suspend fun getQuotes(): List<QuotesEntity>

}