package com.example.retrofitwithmvvmandroom.repository

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.retrofitwithmvvmandroom.api.QuotesService
import com.example.retrofitwithmvvmandroom.db.QuotesDatabase
import com.example.retrofitwithmvvmandroom.db.QuotesEntity
import com.example.retrofitwithmvvmandroom.utils.NetworkUtils

class QuotesRepository(
    private val context: Context,
    private val quotesService: QuotesService,
    private val quotesDatabase: QuotesDatabase
) {

    private val _quoteList = MutableLiveData<Response<List<QuotesEntity>>>()
    val quoteList: LiveData<Response<List<QuotesEntity>>>
        get() = _quoteList

    suspend fun getQuotes() {

        if (NetworkUtils.isNetworkAvailable(context = context)) {
            try {

                val res = quotesService.getQuotes()
                if (res.isNotEmpty()) {
                    val entities = res.map {
                        QuotesEntity(
                            author = it.author,
                            quote = it.quote
                        )
                    }
                    quotesDatabase.quotesDao().insertQuotes(entities)
                    _quoteList.postValue(Response.Success(entities))
                }else{
                    _quoteList.postValue(Response.Error("API error"))
                }
            } catch (e: Exception) {
                _quoteList.postValue(Response.Error(e.message.toString()))
            }
        } else {
            try {
                val quotes = quotesDatabase.quotesDao().getQuotes()
                _quoteList.postValue(Response.Success(quotes))
            } catch (e: Exception) {
                _quoteList.postValue(Response.Error(e.message.toString()))
            }

        }

    }

    suspend fun getQuotesFromBackground() {

        val randomNumber = (Math.random() * 10).toInt()
        // if it returns Json Objects instead of array - we pass pages in getQuotes.
        val res = quotesService.getQuotes()
        if (res.isNotEmpty()) {
            val entities = res.map {
                QuotesEntity(
                    author = it.author,
                    quote = it.quote
                )
            }
            quotesDatabase.quotesDao().insertQuotes(entities)
        }
    }

}