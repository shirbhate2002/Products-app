package dev.vaidilya.dagger_2retrofit.di

import dagger.Module
import dagger.Provides
import dev.vaidilya.dagger_2retrofit.retrofit.FakerAPI
import dev.vaidilya.dagger_2retrofit.utils.Constants
import javax.inject.Singleton
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Retrofit


@Module
class NetworkModule {

    @Singleton
    @Provides
    fun providesRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Singleton
    @Provides
    fun providesFakerAPI(retrofit: Retrofit): FakerAPI {
        return retrofit.create(FakerAPI::class.java)
    }

}