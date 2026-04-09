package com.example.retrofitwithmvvmandroom.api

import com.example.retrofitwithmvvmandroom.models.Quotes
import retrofit2.http.GET


interface QuotesService {

    // Three states of error handling
    // 1. Loading.
    // 2. Success(Data).
    // 3. Error(massage).


    @GET("/Rohit-SBP3/Retrofit-with-MVVM-and-Room/refs/heads/master/quotes_list")
    suspend fun getQuotes(): List<Quotes>

}