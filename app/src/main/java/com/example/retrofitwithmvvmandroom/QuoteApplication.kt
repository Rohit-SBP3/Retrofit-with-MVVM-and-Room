package com.example.retrofitwithmvvmandroom

import android.app.Application
import androidx.work.Constraints
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import com.example.retrofitwithmvvmandroom.api.QuotesService
import com.example.retrofitwithmvvmandroom.api.RetrofitHelper
import com.example.retrofitwithmvvmandroom.db.QuotesDatabase
import com.example.retrofitwithmvvmandroom.repository.QuotesRepository
import com.example.retrofitwithmvvmandroom.worker.QuoteWorker
import java.util.concurrent.TimeUnit

class QuoteApplication() : Application() {

    lateinit var quotesRepository: QuotesRepository

    override fun onCreate() {
        super.onCreate()
        initialize()
        setupWorker()
    }

    private fun setupWorker() {
        val constraint = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
        val workerRequest =
            PeriodicWorkRequest.Builder(QuoteWorker::class.java, 15, TimeUnit.MINUTES)
                .setConstraints(constraint).build()
        WorkManager.getInstance(this).enqueue(workerRequest)
    }

    fun initialize() {

        val quotesService = RetrofitHelper.getInstance().create(QuotesService::class.java)
        val quotesDatabase = QuotesDatabase.getDatabase(context = applicationContext)

        quotesRepository = QuotesRepository(applicationContext, quotesService, quotesDatabase)

    }

}