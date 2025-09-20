package com.abood.project3.presentaion.coinList

import com.abood.project3.domin.model.Coin

data class CoinListState(

    val isLoading : Boolean = false,
    val coins : List<Coin> = emptyList(),
    val error : String = ""
)
