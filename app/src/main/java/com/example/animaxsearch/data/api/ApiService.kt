package com.example.animaxsearch.data.api

import com.example.animaxsearch.data.model.AnimeResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("top/anime")
    suspend fun getTopAnime(): Response<AnimeResponse>
}