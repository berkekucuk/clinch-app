package com.berkekucuk.mmaapp.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlin.time.Instant

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val username: String? = null,
    @ColumnInfo(name = "full_name") val fullName: String? = null,
    @ColumnInfo(name = "avatar_url") val avatarUrl: String? = null,
    @ColumnInfo(name = "points") val points: Int = 0,
    @ColumnInfo(name = "created_at") val createdAt: Instant? = null,
    @ColumnInfo(name = "correct_count", defaultValue = "0") val correctCount: Int = 0,
    @ColumnInfo(name = "decided_count", defaultValue = "0") val decidedCount: Int = 0,
    @ColumnInfo(name = "is_blocked", defaultValue = "0") val isBlocked: Boolean = false,
)
