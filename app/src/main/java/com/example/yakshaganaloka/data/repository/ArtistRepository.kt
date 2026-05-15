package com.example.yakshaganaloka.data.repository

import com.example.yakshaganaloka.data.local.LocalJsonDataSource
import com.example.yakshaganaloka.data.model.Artist
import com.example.yakshaganaloka.data.model.Vesha
import com.example.yakshaganaloka.data.remote.FirestoreDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ArtistRepository @Inject constructor(
    private val firestoreDataSource: FirestoreDataSource,
    private val localJsonDataSource: LocalJsonDataSource
) {
    fun getArtists(): Flow<Result<List<Artist>>> = flow {
        try {
            val remoteArtists = firestoreDataSource.getArtists()
            emit(Result.success(remoteArtists))
        } catch (e: Exception) {
            try {
                val localArtists = localJsonDataSource.loadArtists()
                emit(Result.success(localArtists))
            } catch (localException: Exception) {
                emit(Result.failure(localException))
            }
        }
    }

    fun getArtistById(id: String): Flow<Result<Artist>> = flow {
        try {
            val remoteArtist = firestoreDataSource.getArtistById(id)
            if (remoteArtist != null) {
                emit(Result.success(remoteArtist))
            } else {
                val localArtist = localJsonDataSource.loadArtists().find { it.id == id }
                if (localArtist != null) {
                    emit(Result.success(localArtist))
                } else {
                    emit(Result.failure(Exception("Artist not found")))
                }
            }
        } catch (e: Exception) {
            val localArtist = localJsonDataSource.loadArtists().find { it.id == id }
            if (localArtist != null) {
                emit(Result.success(localArtist))
            } else {
                emit(Result.failure(e))
            }
        }
    }

    suspend fun getVeshasForArtist(artistId: String): List<Vesha> {
        return try {
            // In a real app, we'd query Firestore for veshas with artist_id
            // For now, let's just use local fallback as a simplified version
            localJsonDataSource.loadVeshas().filter { it.artist_id == artistId }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
