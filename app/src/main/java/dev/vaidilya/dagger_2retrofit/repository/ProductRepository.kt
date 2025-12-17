package dev.vaidilya.dagger_2retrofit.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import dev.vaidilya.dagger_2retrofit.db.FakerDB
import dev.vaidilya.dagger_2retrofit.models.Product
import dev.vaidilya.dagger_2retrofit.retrofit.FakerAPI
import javax.inject.Inject

class ProductRepository @Inject constructor(
    private val fakerAPI: FakerAPI,
    private val fakerDB: FakerDB
) {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>>
        get() = _products

    suspend fun getProducts(){
        val result = fakerAPI.getProducts()
        if(result.isSuccessful && result.body() != null){
            fakerDB.getFakerDAO().addProducts(result.body()!!)
            _products.postValue(result.body())
        }
    }

}