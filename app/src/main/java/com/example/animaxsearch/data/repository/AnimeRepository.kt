package com.example.animaxsearch.data.repository

import com.example.animaxsearch.data.api.RetrofitClient

class AnimeRepository {

    suspend fun getTopAnime() =
        RetrofitClient.api.getTopAnime()
}