package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName

data class ExchangeRateDto(
    @SerialName("uuid")
    val uuId: String = "",

    @SerialName("id_moneda_origen")
    val idOriginCoin: String = "",

    @SerialName("id_moneda_destino")
    val idDestinyCoin: String = "",

    @SerialName("id_tipo_cambio")
    val idExchangeType: String = "",

    @SerialName("tasa")
    val rate: Double = 0.0,

    @SerialName("fecha_creacion")
    val createDate: String = "",

    @SerialName("indActivo")
    val indActive: Boolean = true,

    // Objetos relacionados
    val originCoin: CoinDto? = null,
    val destinyCoin: CoinDto? = null,
    val exchangeType: ExchangeRateTypeDto? = null
)
