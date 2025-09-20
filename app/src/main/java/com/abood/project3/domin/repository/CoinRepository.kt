package com.abood.project3.domin.repository

import com.abood.project3.data.remote.dto.CoinDetailsDto
import com.abood.project3.data.remote.dto.CoinDto

interface CoinRepository {


    suspend fun getCoins() : List<CoinDto>

    suspend fun getCoinById(coinId : String) : CoinDetailsDto

}