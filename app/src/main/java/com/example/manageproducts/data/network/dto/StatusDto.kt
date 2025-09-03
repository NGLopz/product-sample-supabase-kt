package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName

data class StatusDto(

    @SerialName("uuid")
    val uuId: String = "",

    @SerialName("estatus")
    val statusName: String,

    @SerialName("descripcion")
    val description: String,

    @SerialName("indActivo")
    val indActive: Boolean,

    @SerialName("id_tipo_estatus")
    val idStatusType: String,
)
