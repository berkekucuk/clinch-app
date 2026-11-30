package com.berkekucuk.mmaapp.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.berkekucuk.mmaapp.data.local.entity.WeeklyLeaderboardEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WeeklyLeaderboardDao {

    @Query(
        """
        SELECT * FROM weekly_leaderboard
        ORDER BY 
            weekly_points DESC, 
            leaderboard_points DESC, 
            created_at ASC
        """
    )
    fun getWeeklyLeaderboard(): Flow<List<WeeklyLeaderboardEntity>>

    @Upsert
    suspend fun upsertWeeklyLeaderboard(users: List<WeeklyLeaderboardEntity>)

    @Query("DELETE FROM weekly_leaderboard")
    suspend fun clearWeeklyLeaderboard()

    @Transaction
    suspend fun replaceWeeklyLeaderboard(users: List<WeeklyLeaderboardEntity>) {
        clearWeeklyLeaderboard()
        if (users.isNotEmpty()) {
            upsertWeeklyLeaderboard(users)
        }
    }
}