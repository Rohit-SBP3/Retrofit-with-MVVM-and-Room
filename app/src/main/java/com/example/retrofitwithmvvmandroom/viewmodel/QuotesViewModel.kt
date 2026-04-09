package com.example.retrofitwithmvvmandroom.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitwithmvvmandroom.db.QuotesEntity
import com.example.retrofitwithmvvmandroom.repository.QuotesRepository
import com.example.retrofitwithmvvmandroom.repository.Response
import kotlinx.coroutines.launch

class QuotesViewModel(private val quotesRepository: QuotesRepository) : ViewModel() {

    init {
        viewModelScope.launch {
            quotesRepository.getQuotes()
        }
    }

    val quotes: LiveData<Response<List<QuotesEntity>>>
        get() = quotesRepository.quoteList

}