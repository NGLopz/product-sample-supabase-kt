package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FlavorsDto(
    @SerialName("uuid")
    val uuid: String = "",

    @SerialName("nombre")
    val name: String,

    @SerialName("indActivo")
    val indActive: Boolean
)
