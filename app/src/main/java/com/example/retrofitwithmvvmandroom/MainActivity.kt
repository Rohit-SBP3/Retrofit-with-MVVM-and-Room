package com.example.retrofitwithmvvmandroom

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.retrofitwithmvvmandroom.repository.Response
import com.example.retrofitwithmvvmandroom.viewmodel.QuotesViewModel
import com.example.retrofitwithmvvmandroom.viewmodel.QuotesViewModelFactory

class MainActivity : AppCompatActivity() {

    lateinit var quotesViewModel: QuotesViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val quotesRepository = (application as QuoteApplication).quotesRepository

        quotesViewModel = ViewModelProvider(
            this,
            QuotesViewModelFactory(quotesRepository)
        )[QuotesViewModel::class.java]

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        quotesViewModel.quotes.observe(this, { it ->
            when(it){
                is Response.Loading -> {}
                is Response.Error -> {
                    Toast.makeText(this, it.errorMessage, Toast.LENGTH_LONG).show()
                }
                is Response.Success -> {
                    Toast.makeText(this, it.data?.size.toString(), Toast.LENGTH_LONG).show()
                    Log.d("Main Activity", it.data.toString())
                }
            }
        })

    }
}