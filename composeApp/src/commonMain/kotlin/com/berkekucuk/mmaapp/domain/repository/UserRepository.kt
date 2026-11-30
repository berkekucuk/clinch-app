package com.berkekucuk.mmaapp.domain.repository

import com.berkekucuk.mmaapp.domain.model.User
import com.berkekucuk.mmaapp.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface UserRepository {
    val blockedUserIds: StateFlow<Set<String>>
    fun getUser(userId: String): Flow<User?>
    fun getUserProfile(userId: String): Flow<UserProfile?>
    suspend fun syncUser(userId: String): Result<Unit>
    suspend fun updateUser(userId: String, fullName: String, username: String, avatarUrl: String): Result<Unit>
    suspend fun uploadAvatar(userId: String, imageBytes: ByteArray): Result<String>
    suspend fun deleteUser(userId: String): Result<Unit>
    suspend fun reportUser(reportedId: String, reason: String): Result<Unit>
    suspend fun reportComment(commentId: String, reason: String): Result<Unit>
    suspend fun reportXFeedComment(commentId: String, reason: String): Result<Unit>
    suspend fun banUserFromComments(userId: String): Result<Unit>
    suspend fun unbanUserFromComments(userId: String): Result<Unit>
    suspend fun getBlockedUsers(): Result<List<User>>
    fun clearBlockedUsers()
    suspend fun deleteCachedUserContent(userId: String)
    suspend fun blockUser(userId: String): Result<Unit>
    suspend fun unblockUser(userId: String): Result<Unit>
    suspend fun searchUsers(query: String): Result<List<User>>
}
