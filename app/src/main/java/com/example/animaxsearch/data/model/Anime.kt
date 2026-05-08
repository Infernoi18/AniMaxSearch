package com.example.animaxsearch.data.model

data class Anime(
    val mal_id: Int,
    val title: String,
    val score: Double,
    val images: Images
)

data class Images(
    val jpg: Jpg
)

data class Jpg(
    val image_url: String
)