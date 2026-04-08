package com.example.retrofitwithmvvmandroom.repository

import androidx.lifecycle.LiveData
import com.example.retrofitwithmvvmandroom.api.QuotesService
import com.example.retrofitwithmvvmandroom.models.QuoteItem
import androidx.lifecycle.MutableLiveData

class QuotesRepository(private val quotesService: QuotesService) {

    private val _quoteList = MutableLiveData< List<QuoteItem>>()
    val quoteList: LiveData<List<QuoteItem>>
        get() = _quoteList

    suspend fun getQuotes() {
        val res = quotesService.getQuotes()
        if(res != null){
            _quoteList.postValue(res)
        }
    }


}