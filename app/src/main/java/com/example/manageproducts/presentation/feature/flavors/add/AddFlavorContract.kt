package com.example.manageproducts.presentation.feature.flavors.add

import com.example.manageproducts.domain.usecase.flavors.CreateFlavorUseCase
import kotlinx.coroutines.flow.Flow

interface AddFlavorContract {
    val navigateAddFlavorSuccess: Flow<CreateFlavorUseCase.Output?>
    val isLoading: Flow<Boolean>
    val showSuccessMessage: Flow<Boolean>
    fun onCreateFlavor(name: String)
    fun onAddMoreFlavorSelected()
    fun onRetrySelected()
}