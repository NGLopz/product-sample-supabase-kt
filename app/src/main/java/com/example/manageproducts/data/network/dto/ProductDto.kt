package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    @SerialName("uuid")
    val uuid: String = "",

    @SerialName("nombre")
    val name: String,

    @SerialName("indActivo")
    val indActive: Boolean,
)
