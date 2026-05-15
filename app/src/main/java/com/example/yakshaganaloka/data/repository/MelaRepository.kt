package com.example.yakshaganaloka.data.repository

import com.example.yakshaganaloka.data.local.LocalJsonDataSource
import com.example.yakshaganaloka.data.model.Mela
import com.example.yakshaganaloka.data.remote.FirestoreDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MelaRepository @Inject constructor(
    private val firestoreDataSource: FirestoreDataSource,
    private val localJsonDataSource: LocalJsonDataSource
) {
    fun getMelas(): Flow<Result<List<Mela>>> = flow {
        try {
            val remoteMelas = firestoreDataSource.getMelas()
            emit(Result.success(remoteMelas))
        } catch (e: Exception) {
            try {
                val localMelas = localJsonDataSource.loadMelas()
                emit(Result.success(localMelas))
            } catch (localException: Exception) {
                emit(Result.failure(localException))
            }
        }
    }
}
