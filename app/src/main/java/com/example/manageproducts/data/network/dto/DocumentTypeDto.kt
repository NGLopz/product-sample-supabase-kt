package com.example.manageproducts.data.network.dto

import kotlinx.serialization.SerialName

data class DocumentTypeDto(
    @SerialName("uuid")
    val uuId: String = "",

    @SerialName("identificador")
    val identifier: String,
)
