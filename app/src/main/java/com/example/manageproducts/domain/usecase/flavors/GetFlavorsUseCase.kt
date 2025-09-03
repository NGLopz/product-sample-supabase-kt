package com.example.manageproducts.domain.usecase.flavors

import com.example.manageproducts.domain.model.Flavor
import com.example.manageproducts.domain.model.Product
import com.example.manageproducts.domain.usecase.GetProductsUseCase
import com.example.manageproducts.domain.usecase.UseCase

interface GetFlavorsUseCase : UseCase<Unit, GetFlavorsUseCase.Output>  {

    sealed class Output {
        class Success(val data: List<Flavor>): Output()
        object Failure : Output()
    }
}