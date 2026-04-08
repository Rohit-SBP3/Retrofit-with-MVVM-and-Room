package com.example.retrofitwithmvvmandroom

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.retrofitwithmvvmandroom.api.QuotesService
import com.example.retrofitwithmvvmandroom.api.RetrofitHelper
import com.example.retrofitwithmvvmandroom.repository.QuotesRepository
import com.example.retrofitwithmvvmandroom.viewmodel.QuotesViewModel
import com.example.retrofitwithmvvmandroom.viewmodel.QuotesViewModelFactory

class MainActivity : AppCompatActivity() {

    lateinit var quotesViewModel: QuotesViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val quotesService = RetrofitHelper.getInstance().create(QuotesService::class.java)

        val quotesRepository = QuotesRepository(quotesService)

        quotesViewModel = ViewModelProvider(
            this,
            QuotesViewModelFactory(quotesRepository)
        )[QuotesViewModel::class.java]

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        quotesViewModel.quotes.observe(this, {
            Log.d("Main Activity", it.toString())
        })

    }
}