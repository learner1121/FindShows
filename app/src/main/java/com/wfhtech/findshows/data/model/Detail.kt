package com.wfhtech.findshows.data.model

data class DetailItem(
    val id: Int,
    val title: String,
    val poster: String?,
    val releaseDate: String?,
    val plot_overview: String?
)