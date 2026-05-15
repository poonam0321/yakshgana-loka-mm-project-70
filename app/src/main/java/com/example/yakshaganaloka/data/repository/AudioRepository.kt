package com.example.yakshaganaloka.data.repository

import com.example.yakshaganaloka.data.local.LocalJsonDataSource
import com.example.yakshaganaloka.data.model.AudioClip
import com.example.yakshaganaloka.data.remote.FirestoreDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AudioRepository @Inject constructor(
    private val firestoreDataSource: FirestoreDataSource,
    private val localJsonDataSource: LocalJsonDataSource
) {
    fun getAudioClips(): Flow<Result<List<AudioClip>>> = flow {
        try {
            val remoteClips = firestoreDataSource.getAudioClips()
            emit(Result.success(remoteClips))
        } catch (e: Exception) {
            try {
                val localClips = localJsonDataSource.loadAudioClips()
                emit(Result.success(localClips))
            } catch (localException: Exception) {
                emit(Result.failure(localException))
            }
        }
    }
}
