package com.example.manageproducts.domain.usecase.flavors.impl

import com.example.manageproducts.data.repository.FlavorRepository
import com.example.manageproducts.data.repository.ProductRepository
import com.example.manageproducts.domain.model.Flavor
import com.example.manageproducts.domain.model.Product
import com.example.manageproducts.domain.usecase.GetProductsUseCase
import com.example.manageproducts.domain.usecase.flavors.GetFlavorsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GetFlavorsUseCaseImpl @Inject constructor(private val flavorRepository: FlavorRepository) : GetFlavorsUseCase{


    override suspend fun execute(input: Unit): GetFlavorsUseCase.Output =
        withContext(Dispatchers.IO) {
            val result = flavorRepository.getFlavors()
            return@withContext result?.let { it ->
                GetFlavorsUseCase.Output.Success(data = it.map {
                    Flavor(
                        uuid = it.uuid ,
                        name = it.name,
                        indActive = it.indActive
                    )
                })
            } ?: GetFlavorsUseCase.Output.Failure
        }


}
