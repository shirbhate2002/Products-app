package dev.vaidilya.dagger_2retrofit.di

import dagger.Component
import dev.vaidilya.dagger_2retrofit.MainActivity
import javax.inject.Singleton

@Singleton
@Component(modules = [NetworkModule::class])
interface ApplicationComponent {

    fun inject(mainActivity: MainActivity)

}