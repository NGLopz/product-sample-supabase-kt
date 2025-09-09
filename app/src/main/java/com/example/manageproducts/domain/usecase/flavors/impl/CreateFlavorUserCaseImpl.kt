package com.example.manageproducts.domain.usecase.flavors.impl

import com.example.manageproducts.data.repository.FlavorRepository
import com.example.manageproducts.data.repository.ProductRepository
import com.example.manageproducts.domain.usecase.CreateProductUseCase
import com.example.manageproducts.domain.usecase.flavors.CreateFlavorUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class CreateFlavorUserCaseImpl @Inject constructor(private val flavorRepository: FlavorRepository) : CreateFlavorUseCase {


    override suspend fun execute(input: CreateFlavorUseCase.Input): CreateFlavorUseCase.Output {
        return try {
            withContext(Dispatchers.IO) {
                val result = flavorRepository.createFlavor(flavor = input.flavor)
                if (result) {
                    CreateFlavorUseCase.Output.Success(result = result)
                } else {
                    CreateFlavorUseCase.Output.Failure()
                }
            }
        } catch (e: Exception) {
            return CreateFlavorUseCase.Output.Failure.Conflict

        }
    }

}