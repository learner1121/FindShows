package com.wfhtech.findshows.data.model

data class Movie(
    val id : Int,
    val title : String,
    val poster: String?,
    val year: String?,
    val runtimeMinutes: Int?
)