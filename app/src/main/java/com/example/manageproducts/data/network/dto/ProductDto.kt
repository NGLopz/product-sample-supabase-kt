package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(

    @SerialName("product_name")
    val name: String,

    @SerialName("price")
    val price: Double,

    @SerialName("image")
    val image: String? = "",

    @SerialName("id")
    val id: Int = -1,

    @SerialName("uuId")
    val uuId: String = "",
)
