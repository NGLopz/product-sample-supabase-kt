package com.example.manageproducts.domain.usecase

interface DeleteProductUseCase: UseCase<DeleteProductUseCase.Input, DeleteProductUseCase.Output> {
    class Input(val productId: Int)

    sealed class Output {
        object Success: Output()
    }
}