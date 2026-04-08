package com.example.retrofitwithmvvmandroom.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.retrofitwithmvvmandroom.repository.QuotesRepository

class QuotesViewModelFactory(private val quotesRepository: QuotesRepository) :
    ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return QuotesViewModel(quotesRepository) as T
    }

}