package com.example.manageproducts.domain.model

data class Status(
    val uuId: String = "",
    val statusName: String,
    val description: String,
    val indActive: Boolean,
    val idStatusType: String
)
