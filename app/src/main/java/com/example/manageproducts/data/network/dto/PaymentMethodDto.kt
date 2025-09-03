package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName

data class PaymentMethodDto(
    @SerialName("uuid")
    val uuId: String = "",

    @SerialName("nombre_metodo")
    val paymentMethodName: String = "",

    @SerialName("id_moneda")
    val idCoin: String = "",

    @SerialName("indActivo")
    val indActive: Boolean
)
