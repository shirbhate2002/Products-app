package dev.vaidilya.dagger_2retrofit.db

import androidx.room.Database
import androidx.room.RoomDatabase
import dev.vaidilya.dagger_2retrofit.models.Product


@Database(
    entities = [Product::class],
    version = 1
)
abstract class FakerDB : RoomDatabase() {

    abstract fun getFakerDAO(): FakerDAO


}