package com.example.manageproducts.domain.model

data class PaymentMethod(
    val uuId: String = "",
    val paymentMethodName: String = "",
    val idCoin: String = "",
    val coin: Coin? = null,
    val indActive: Boolean
)
