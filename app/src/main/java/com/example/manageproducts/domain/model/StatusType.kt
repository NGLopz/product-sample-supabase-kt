package com.example.manageproducts.domain.model

import kotlinx.serialization.SerialName

data class StatusType(
    val uuId: String = "",
    val statusTypeName: String,
    val indActive: Boolean,
)
