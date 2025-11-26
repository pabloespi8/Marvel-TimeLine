package com.example.marveltimeline.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.marveltimeline.data.local.dao.CharacterDao
import com.example.marveltimeline.data.local.dao.MovieDao
import com.example.marveltimeline.data.local.entities.MovieEntity
import com.example.marveltimeline.data.local.entities.CharacterEntity
import com.example.marveltimeline.data.local.entities.MovieCharacterCrossRef

@Database(
    entities = [
        MovieEntity::class,
        CharacterEntity::class,
        MovieCharacterCrossRef::class
    ],
    version = 4,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class MarvelDatabase : RoomDatabase() {
    abstract fun movieDao(): MovieDao
    abstract fun characterDao(): CharacterDao
    companion object {
        const val DATABASE_NAME = "marvel_timeline_db"
    }
}
