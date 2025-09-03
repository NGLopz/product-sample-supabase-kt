package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName

data class CoinDto(

    @SerialName("uuid")
    val uuId: String = "",
    @SerialName("moneda")
    val coinName: String,
    @SerialName("simbolo")
    val symbol: String,
    @SerialName("indActivo")
    val indActive: Boolean

)
