package com.example.manageproducts.presentation.feature.flavors.flavorlist

import com.example.manageproducts.domain.model.Flavor
import com.example.manageproducts.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface FlavorListContract {
    val flavorList: Flow<List<Flavor>?>
    fun removeItem(flavor: Flavor)
    fun getFlavors()
}