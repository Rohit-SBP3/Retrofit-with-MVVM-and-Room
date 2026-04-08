package com.example.retrofitwithmvvmandroom.api

import androidx.lifecycle.MutableLiveData
import retrofit2.Response
import com.example.retrofitwithmvvmandroom.models.QuoteItem
import retrofit2.http.GET


interface QuotesService {

    @GET("/Rohit-SBP3/Retrofit-with-MVVM-and-Room/refs/heads/master/quotes_list")
    suspend fun getQuotes(): List<QuoteItem>

}