package com.example.manageproducts.domain.usecase.flavors

import com.example.manageproducts.domain.model.Flavor
import com.example.manageproducts.domain.usecase.UseCase

interface CreateFlavorUseCase : UseCase<CreateFlavorUseCase.Input, CreateFlavorUseCase.Output> {
    class Input(val flavor: Flavor)
    sealed class Output {
        class Success(val result: Boolean) : Output()
        open class Failure : Output() {
            object Conflict : Failure()
            object Unauthorized : Failure()
            object BadRequest : Failure()
            object InternalError : Failure()
        }
    }
}