package com.example.manageproducts.domain.model

data class ExchangeRate(
    val uuId: String = "",
    val idOriginCoin: String = "",
    val idDestinyCoin: String = "",
    val idExchangeType: String = "",
    val rate: Double = 0.0,
    val createDate: String = "",
)
