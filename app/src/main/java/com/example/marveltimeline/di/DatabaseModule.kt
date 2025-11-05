package com.example.marveltimeline.di

import android.content.Context
import androidx.room.Room
import com.example.marveltimeline.data.local.MarvelDatabase
import com.example.marveltimeline.data.local.dao.CharacterDao
import com.example.marveltimeline.data.local.dao.MovieDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideMarvelDatabase(
        @ApplicationContext context: Context
    ): MarvelDatabase {
        return Room.databaseBuilder(
            context,
            MarvelDatabase::class.java,
            MarvelDatabase.DATABASE_NAME
        )
            .fallbackToDestructiveMigration()
            .build()
    }
    @Provides
    @Singleton
    fun provideMovieDao(database: MarvelDatabase): MovieDao {
        return database.movieDao()
    }
    @Provides
    @Singleton
    fun provideCharacterDao(database: MarvelDatabase): CharacterDao {
        return database.characterDao()
    }
}
