package com.example.manageproducts.presentation.feature.flavors.flavorlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manageproducts.domain.model.Flavor
import com.example.manageproducts.domain.usecase.flavors.GetFlavorsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FlavorListViewModel  @Inject constructor(private val getFlavorsUseCase: GetFlavorsUseCase,) : ViewModel(

) , FlavorListContract {


    private val _flavorList = MutableStateFlow<List<Flavor>?>(listOf())
    override val flavorList: Flow<List<Flavor>?> = _flavorList


    private val _isLoading = MutableStateFlow(false)
    val isLoading: Flow<Boolean> = _isLoading

    init {
        getFlavors()
    }


    override fun getFlavors() {
        viewModelScope.launch {
            when (val result = getFlavorsUseCase.execute(input = Unit)) {
                is GetFlavorsUseCase.Output.Success -> {
                    _flavorList.emit(result.data)
                }
                is GetFlavorsUseCase.Output.Failure -> {

                }
            }
        }
    }

    override fun removeItem(flavor: Flavor) {
        viewModelScope.launch {
            val newList = mutableListOf<Flavor>().apply { _flavorList.value?.let { addAll(it) } }
            newList.remove(flavor)
            _flavorList.emit(newList.toList())

            // Call api to remove
            //deleteProductUseCase.execute(DeleteProductUseCase.Input(productId = flavor.uuid))
            // Then fetch again
            getFlavors()
        }
    }

}