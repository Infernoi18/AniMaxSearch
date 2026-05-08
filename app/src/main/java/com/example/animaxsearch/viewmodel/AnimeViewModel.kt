package com.example.animaxsearch.viewmodel

import androidx.lifecycle.*
import com.example.animaxsearch.data.model.Anime
import com.example.animaxsearch.data.repository.AnimeRepository
import kotlinx.coroutines.launch

class AnimeViewModel : ViewModel() {

    private val repository = AnimeRepository()

    private val _animeList = MutableLiveData<List<Anime>>()
    val animeList: LiveData<List<Anime>> = _animeList

    fun fetchAnime() {
        viewModelScope.launch {
            try {
                val response = repository.getTopAnime()
                if (response.isSuccessful) {
                    _animeList.value = response.body()?.data
                    android.util.Log.d("API_DEBUG", "Success: ${response.body()?.data?.size}")
                } else {
                    android.util.Log.e("API_DEBUG", "Error Code: ${response.code()}")
                }
            } catch (e: Exception) {
                android.util.Log.e("API_DEBUG", "Exception: ${e.message}")
            }
        }
    }
}