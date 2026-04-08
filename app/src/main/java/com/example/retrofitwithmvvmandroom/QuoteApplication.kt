package com.example.retrofitwithmvvmandroom

import android.app.Application
import com.example.retrofitwithmvvmandroom.api.QuotesService
import com.example.retrofitwithmvvmandroom.api.RetrofitHelper
import com.example.retrofitwithmvvmandroom.db.QuotesDatabase
import com.example.retrofitwithmvvmandroom.repository.QuotesRepository

class QuoteApplication() : Application() {

    lateinit var quotesRepository: QuotesRepository

    override fun onCreate() {
        super.onCreate()
        initialize()
    }

    fun initialize() {

        val quotesService = RetrofitHelper.getInstance().create(QuotesService::class.java)
        val quotesDatabase = QuotesDatabase.getDatabase(context = applicationContext)

        quotesRepository = QuotesRepository(applicationContext, quotesService, quotesDatabase)

    }

}