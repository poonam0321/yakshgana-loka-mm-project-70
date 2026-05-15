package com.example.yakshaganaloka.di

import android.content.Context
import com.example.yakshaganaloka.data.local.LocalJsonDataSource
import com.example.yakshaganaloka.data.remote.FirestoreDataSource
import com.example.yakshaganaloka.data.repository.*
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideFirebaseFirestore(): FirebaseFirestore = Firebase.firestore

    @Provides
    @Singleton
    fun provideLocalJsonDataSource(@ApplicationContext context: Context): LocalJsonDataSource {
        return LocalJsonDataSource(context)
    }

    @Provides
    @Singleton
    fun provideFirestoreDataSource(firestore: FirebaseFirestore): FirestoreDataSource {
        return FirestoreDataSource(firestore)
    }

    @Provides
    @Singleton
    fun providePerformanceRepository(
        firestoreDataSource: FirestoreDataSource,
        localJsonDataSource: LocalJsonDataSource
    ): PerformanceRepository {
        return PerformanceRepository(firestoreDataSource, localJsonDataSource)
    }

    @Provides
    @Singleton
    fun provideArtistRepository(
        firestoreDataSource: FirestoreDataSource,
        localJsonDataSource: LocalJsonDataSource
    ): ArtistRepository {
        return ArtistRepository(firestoreDataSource, localJsonDataSource)
    }

    @Provides
    @Singleton
    fun provideMelaRepository(
        firestoreDataSource: FirestoreDataSource,
        localJsonDataSource: LocalJsonDataSource
    ): MelaRepository {
        return MelaRepository(firestoreDataSource, localJsonDataSource)
    }

    @Provides
    @Singleton
    fun provideAudioRepository(
        firestoreDataSource: FirestoreDataSource,
        localJsonDataSource: LocalJsonDataSource
    ): AudioRepository {
        return AudioRepository(firestoreDataSource, localJsonDataSource)
    }

    @Provides
    @Singleton
    fun provideGeminiRepository(): GeminiRepository {
        return GeminiRepository()
    }
}
