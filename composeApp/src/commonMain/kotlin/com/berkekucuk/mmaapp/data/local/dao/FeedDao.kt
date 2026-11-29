package com.berkekucuk.mmaapp.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.berkekucuk.mmaapp.data.local.entity.FeedPostEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FeedDao {

    @Query("SELECT * FROM x_feed_posts ORDER BY published_at DESC, id DESC LIMIT :limit OFFSET :offset")
    fun getPosts(limit: Int, offset: Int): Flow<List<FeedPostEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM x_feed_posts LIMIT 1 OFFSET :offset)")
    suspend fun hasPosts(offset: Int): Boolean

    @Query("SELECT * FROM x_feed_posts WHERE id = :id")
    fun getPost(id: String): Flow<FeedPostEntity?>

    @Query("UPDATE x_feed_posts SET comment_count = MAX(comment_count + :delta, 0) WHERE id = :id")
    suspend fun adjustCommentCount(id: String, delta: Int)

    @Upsert
    suspend fun upsertPosts(posts: List<FeedPostEntity>)

    @Query("DELETE FROM x_feed_posts WHERE id = :id")
    suspend fun deletePost(id: String)

    @Query("DELETE FROM x_feed_posts")
    suspend fun deleteAll()

    @Query("DELETE FROM x_feed_posts WHERE id NOT IN (:retainedIds)")
    suspend fun deletePostsExcept(retainedIds: List<String>)

    @Transaction
    suspend fun replacePosts(posts: List<FeedPostEntity>) {
        val newIds = posts.map { it.id }
        if (newIds.isEmpty()) {
            deleteAll()
        } else {
            deletePostsExcept(newIds)
            upsertPosts(posts)
        }
    }
}
