package dev.vaidilya.dagger_2retrofit.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.vaidilya.dagger_2retrofit.models.Product
import dev.vaidilya.dagger_2retrofit.repository.ProductRepository
import kotlinx.coroutines.launch

class MainViewModel constructor(private val repository: ProductRepository): ViewModel() {


    val productsLiveData: LiveData<List<Product>>
        get()=repository.products


    init{
        viewModelScope.launch {
            repository.getProducts()
        }
    }

}