package com.example.manageproducts.presentation.feature.flavors.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manageproducts.domain.model.Flavor
import com.example.manageproducts.domain.model.Product
import com.example.manageproducts.domain.usecase.CreateProductUseCase
import com.example.manageproducts.domain.usecase.flavors.CreateFlavorUseCase
import com.example.manageproducts.presentation.feature.addproduct.AddProductContract
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddFlavorViewModel @Inject constructor(
    private val createFlavorUseCase: CreateFlavorUseCase,
) : ViewModel(), AddFlavorContract {

    private val _navigateAddFlavorSuccess = MutableStateFlow<CreateFlavorUseCase.Output?>(null)
    override val navigateAddFlavorSuccess: Flow<CreateFlavorUseCase.Output?> = _navigateAddFlavorSuccess

    private val _isLoading = MutableStateFlow(false)
    override val isLoading: Flow<Boolean> = _isLoading

    private val _showSuccessMessage = MutableStateFlow(false)
    override val showSuccessMessage: Flow<Boolean> = _showSuccessMessage


    override fun onCreateFlavor(name: String) {
        if (name.isEmpty()) return
        viewModelScope.launch {
            _isLoading.value = true
            val flavor = Flavor(
                uuid = "",
                name = name,
                indActive = true
            )
            when (val result =
                createFlavorUseCase.execute(CreateFlavorUseCase.Input(flavor = flavor))) {
                is CreateFlavorUseCase.Output.Success -> {
                    _isLoading.value = false
                    _showSuccessMessage.emit(true)
                    _navigateAddFlavorSuccess.value = result
                }
                is CreateFlavorUseCase.Output.Failure -> {
                    _isLoading.value = false
                    _navigateAddFlavorSuccess.value = result
                }
            }

        }
    }

    override fun onAddMoreFlavorSelected() {
        _navigateAddFlavorSuccess.value = null
    }

    override fun onRetrySelected() {
        _navigateAddFlavorSuccess.value = null
    }

}