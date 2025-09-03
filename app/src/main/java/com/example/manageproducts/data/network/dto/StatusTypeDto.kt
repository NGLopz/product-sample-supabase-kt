package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName

data class StatusTypeDto(

    @SerialName("uuid")
    val uuId: String = "",

    @SerialName("tipo_estatus")
    val statusTypeName: String,

    @SerialName("indActivo")
    val indActive: Boolean,
)
