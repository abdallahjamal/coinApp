package com.abood.project3.data.reposotry

import com.abood.project3.data.remote.CoinPaprikaApi
import com.abood.project3.data.remote.dto.CoinDetailsDto
import com.abood.project3.data.remote.dto.CoinDto
import com.abood.project3.domin.repository.CoinRepository
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val api : CoinPaprikaApi
)  :   CoinRepository{

    override suspend fun getCoins(): List<CoinDto> {
       return api.getCoins()
    }

    override suspend fun getCoinById(coinId: String): CoinDetailsDto {
        return api.getCoinsById(coinId = coinId)
    }

}