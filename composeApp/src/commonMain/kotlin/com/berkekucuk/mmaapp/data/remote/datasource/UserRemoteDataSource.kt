package com.berkekucuk.mmaapp.data.remote.datasource

import com.berkekucuk.mmaapp.data.remote.dto.UserDto

interface UserRemoteDataSource {

    suspend fun fetchUser(userId: String): UserDto
    suspend fun updateUser(fullName: String, username: String, avatarUrl: String)
    suspend fun uploadAvatar(userId: String, imageBytes: ByteArray): String
    suspend fun deleteUser(userId: String)
    suspend fun reportUser(reason: String, reportedId: String? = null, commentId: String? = null, feedCommentId: String? = null)
    suspend fun banUserFromComments(userId: String)
    suspend fun unbanUserFromComments(userId: String)
    suspend fun searchUsers(query: String): List<UserDto>
    suspend fun fetchBlockedUsers(): List<UserDto>
    suspend fun blockUser(userId: String)
    suspend fun unblockUser(userId: String)
}
