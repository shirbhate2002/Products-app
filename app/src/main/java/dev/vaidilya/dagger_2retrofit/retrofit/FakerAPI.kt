package dev.vaidilya.dagger_2retrofit.retrofit

import dev.vaidilya.dagger_2retrofit.models.Product
import retrofit2.Response
import retrofit2.http.GET

interface FakerAPI {

    @GET("products")
    suspend fun getProducts(): Response<List<Product>>

}