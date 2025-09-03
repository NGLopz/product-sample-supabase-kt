package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName

data class ExchangeRateTypeDto(
    @SerialName("uuid")
    val uuId: String = "",
    @SerialName("tipo_cambio")
    val exchangeRateType: String,
    @SerialName("indActivo")
    val indActive: Boolean

)
