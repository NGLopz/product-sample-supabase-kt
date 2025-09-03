package com.example.manageproducts.domain.model

import kotlinx.serialization.SerialName

data class Coin(
    val uuId: String = "",
    val coinName: String,
    val symbol: String,
    val indActive: Boolean
)
