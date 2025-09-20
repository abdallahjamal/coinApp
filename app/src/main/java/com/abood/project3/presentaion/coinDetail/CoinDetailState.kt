package com.abood.project3.presentaion.coinDetail

import com.abood.project3.domin.model.Coin
import com.abood.project3.domin.model.CoinDetail

data class CoinDetailState(
    val isLoading : Boolean = false,
    val coins : CoinDetail? = null,
    val error : String = ""
)
