package com.abood.project3.domin.model

import com.abood.project3.data.remote.dto.TeamMember

data class CoinDetail(
    val coinId : String,
    val name : String,
    val description : String,
    val symbol : String,
    val rank : Int,
    val isActive :  Boolean,
    val tags : List<String>,
    val team : List<TeamMember>
)
