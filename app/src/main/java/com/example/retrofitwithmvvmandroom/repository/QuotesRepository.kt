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

    private val _quoteList = MutableLiveData<List<QuotesEntity>>()
    val quoteList: LiveData<List<QuotesEntity>>
        get() = _quoteList

    suspend fun getQuotes() {

        if (NetworkUtils.isNetworkAvailable(context = context)) {
            val res = quotesService.getQuotes()
            if (res.isNotEmpty()) {
                val entities = res.map {
                    QuotesEntity(
                        author = it.author,
                        quote = it.quote
                    )
                }
                quotesDatabase.quotesDao().insertQuotes(entities)
                _quoteList.postValue(entities)
            }
        } else {
            val quotes = quotesDatabase.quotesDao().getQuotes()
            _quoteList.postValue(quotes)
        }

    }


}