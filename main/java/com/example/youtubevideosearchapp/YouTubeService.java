package com.example.youtubevideosearchapp;

import com.example.youtubevideosearchapp.model.SearchResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface YouTubeService {

    @GET("youtube/v3/search")
    Call<SearchResponse> searchVideos(

            @Query("part") String part,
            @Query("q") String query,
            @Query("type") String type,
            @Query("maxResults") int maxResults,
            @Query("key") String key
    );
}