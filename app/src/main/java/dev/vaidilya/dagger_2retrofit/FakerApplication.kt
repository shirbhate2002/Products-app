package dev.vaidilya.dagger_2retrofit

import android.app.Application
import dev.vaidilya.dagger_2retrofit.di.ApplicationComponent
import dev.vaidilya.dagger_2retrofit.di.DaggerApplicationComponent

class FakerApplication: Application() {

    lateinit var applicationComponent: ApplicationComponent

    override fun onCreate() {
        super.onCreate()

        applicationComponent= DaggerApplicationComponent.factory().create(this)

    }

}