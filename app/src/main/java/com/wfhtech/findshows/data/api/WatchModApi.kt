package com.wfhtech.findshows.data.api

import com.wfhtech.findshows.data.model.DetailItem
import com.wfhtech.findshows.data.model.Movie
import com.wfhtech.findshows.data.model.Show
import okhttp3.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface WatchModApi {

    @GET("list-titles/")
    suspend fun getMovies(
        @Query("apiKey") apiKey: String,
        @Query("types") type : String = "movie"
    ): WatchResponse<Movie>

    @GET("list-titles/")
    suspend fun getShows(
        @Query("apiKey") apiKey: String,
        @Query("types") type : String = "tv_series"
    ): WatchResponse<Show>

    @GET("title/{id}/details/")
    suspend fun getDetail(
        @Path("id") id: Int,
        @Query("apiKey") apiKey: String
    ): DetailItem

}