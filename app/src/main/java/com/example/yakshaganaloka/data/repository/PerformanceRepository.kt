package com.example.yakshaganaloka.data.repository

import com.example.yakshaganaloka.data.local.LocalJsonDataSource
import com.example.yakshaganaloka.data.model.PerformanceEvent
import com.example.yakshaganaloka.data.remote.FirestoreDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PerformanceRepository @Inject constructor(
    private val firestoreDataSource: FirestoreDataSource,
    private val localJsonDataSource: LocalJsonDataSource
) {
    fun getTonightShows(date: String): Flow<Result<List<PerformanceEvent>>> = flow {
        try {
            val remoteEvents = firestoreDataSource.getPerformanceEventsByDate(date)
            emit(Result.success(remoteEvents))
        } catch (e: Exception) {
            // Fallback to local JSON
            try {
                val localEvents = localJsonDataSource.loadPerformanceEvents()
                    .filter { it.event_date == date }
                emit(Result.success(localEvents))
            } catch (localException: Exception) {
                emit(Result.failure(localException))
            }
        }
    }
}
