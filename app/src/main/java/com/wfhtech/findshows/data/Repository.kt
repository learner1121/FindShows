package com.wfhtech.findshows.data

import com.wfhtech.findshows.data.api.WatchModApi
import com.wfhtech.findshows.data.model.DetailItem
import com.wfhtech.findshows.data.model.Movie
import com.wfhtech.findshows.data.model.Show
import com.wfhtech.findshows.utils.Constants
import javax.inject.Inject

class Repository @Inject constructor(
    private val api: WatchModApi
) {
    suspend fun getMovies(): List<Movie>{
        return api.getMovies(Constants.API_KEY).titles
    }
    suspend fun getTvShows():List<Show>{
        return api.getShows(Constants.API_KEY).titles
    }
    suspend fun getDetail(id: Int): DetailItem {
        return api.getDetail(
            id = id,
            apiKey = Constants.API_KEY
        )
    }
}