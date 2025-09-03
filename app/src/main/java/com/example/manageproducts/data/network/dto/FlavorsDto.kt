package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName

data class FlavorsDto(
    @SerialName("uuid")
    val uuid: String = "",

    @SerialName("nombre")
    val name: String,

    @SerialName("indActivo")
    val indActive: Boolean
)
