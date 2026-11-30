package com.berkekucuk.mmaapp.data.remote.supabase

import com.berkekucuk.mmaapp.core.utils.DateTimeProvider
import com.berkekucuk.mmaapp.data.remote.datasource.UserRemoteDataSource
import com.berkekucuk.mmaapp.data.remote.dto.UserDto
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.storage.storage
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class UserSupabaseAPI(
    private val client: SupabaseClient,
    private val dateTimeProvider: DateTimeProvider
) : UserRemoteDataSource {

    override suspend fun fetchUser(userId: String): UserDto {
        return client.postgrest.rpc(
            function = "get_profile_v2",
            parameters = buildJsonObject {
                put("p_user_id", userId)
            }
        ).decodeList<UserDto>().first()
    }

    override suspend fun updateUser(fullName: String, username: String, avatarUrl: String) {
        client.postgrest.rpc(
            function = "update_profile",
            parameters = buildJsonObject {
                put("p_full_name", fullName)
                put("p_username", username)
                put("p_avatar_url", avatarUrl)
            }
        )
    }

    override suspend fun uploadAvatar(userId: String, imageBytes: ByteArray): String {
        val bucket = client.storage.from("avatars")
        val path = "$userId/avatar_${dateTimeProvider.now.toEpochMilliseconds()}.jpg"
        bucket.upload(path, imageBytes) {
            upsert = true
        }
        return bucket.publicUrl(path)
    }

    override suspend fun deleteUser(userId: String) {
        client.postgrest.rpc("delete_my_account")
    }

    override suspend fun reportUser(reason: String, reportedId: String?, commentId: String?, feedCommentId: String?) {
        client.postgrest.rpc(
            function = "report_user",
            parameters = buildJsonObject {
                put("p_reason", reason)
                reportedId?.let { put("p_reported_id", it) }
                commentId?.let { put("p_comment_id", it) }
                feedCommentId?.let { put("p_x_feed_comment_id", it) }
            }
        )
    }

    override suspend fun banUserFromComments(userId: String) {
        client.postgrest.rpc(
            function = "ban_user_from_comments",
            parameters = buildJsonObject {
                put("p_user_id", userId)
            }
        )
    }

    override suspend fun unbanUserFromComments(userId: String) {
        client.postgrest.rpc(
            function = "unban_user_from_comments",
            parameters = buildJsonObject {
                put("p_user_id", userId)
            }
        )
    }

    override suspend fun searchUsers(query: String): List<UserDto> {
        return client.postgrest.rpc(
            function = "search_profiles",
            parameters = buildJsonObject {
                put("search_query", query)
            }
        ).decodeList<UserDto>()
    }

    override suspend fun fetchBlockedUsers(): List<UserDto> {
        return client.postgrest.rpc(
            function = "get_blocked_users"
        ).decodeList<UserDto>()
    }

    override suspend fun blockUser(userId: String) {
        client.postgrest.rpc(
            function = "block_user",
            parameters = buildJsonObject {
                put("p_user_id", userId)
            }
        )
    }

    override suspend fun unblockUser(userId: String) {
        client.postgrest.rpc(
            function = "unblock_user",
            parameters = buildJsonObject {
                put("p_user_id", userId)
            }
        )
    }
}
