package com.example.manageproducts.domain.model

import kotlinx.serialization.SerialName

data class Flavor(
    val uuid: String = "",
    val name: String,
    val indActive: Boolean
)
