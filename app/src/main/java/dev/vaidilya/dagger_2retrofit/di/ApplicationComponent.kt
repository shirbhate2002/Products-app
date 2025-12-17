package dev.vaidilya.dagger_2retrofit.di

import android.content.Context
import dagger.BindsInstance
import dagger.Component
import dev.vaidilya.dagger_2retrofit.MainActivity
import javax.inject.Singleton

@Singleton
@Component(modules = [NetworkModule::class,DatabaseModule::class])
interface ApplicationComponent {

    fun inject(mainActivity: MainActivity)

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): ApplicationComponent
//        fun setContext(): Factory
    }

}