package com.abood.project3.data.remote

import com.abood.project3.data.remote.dto.CoinDetailsDto
import com.abood.project3.data.remote.dto.CoinDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CoinPaprikaApi {


    @GET("/v1/coins")
    suspend fun getCoins() : List<CoinDto>


    @GET("/v1/coins/{coinId}")
    suspend fun getCoinsById(@Path("coinId") coinId : String) : CoinDetailsDto



}