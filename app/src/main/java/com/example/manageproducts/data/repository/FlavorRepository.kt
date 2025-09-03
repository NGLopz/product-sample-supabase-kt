package com.example.manageproducts.data.repository

import com.example.manageproducts.data.network.dto.FlavorsDto
import com.example.manageproducts.data.network.dto.ProductDto
import com.example.manageproducts.domain.model.Flavor
import com.example.manageproducts.domain.model.Product

interface FlavorRepository {
    suspend fun createFlavor(flavor: Flavor): Boolean
    suspend fun getFlavors(): List<FlavorsDto>?
    suspend fun getFlavor(id: String): FlavorsDto
    suspend fun deleteFlavor(id: String)
    suspend fun updateFlavor(
        id: String, name: String
    )
}