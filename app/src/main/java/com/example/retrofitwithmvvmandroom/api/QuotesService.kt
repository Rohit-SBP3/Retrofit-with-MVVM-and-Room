package com.example.retrofitwithmvvmandroom.api

import com.example.retrofitwithmvvmandroom.models.Quotes
import retrofit2.http.GET


interface QuotesService {

    @GET("/Rohit-SBP3/Retrofit-with-MVVM-and-Room/refs/heads/master/quotes_list")
    suspend fun getQuotes(): List<Quotes>

}