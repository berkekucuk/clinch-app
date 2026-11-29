package com.berkekucuk.mmaapp.data.remote.datasource

import com.berkekucuk.mmaapp.data.remote.dto.FeedPostDto

interface FeedRemoteDataSource {
    suspend fun fetchPosts(limit: Int, offset: Int): List<FeedPostDto>
    suspend fun fetchPost(id: String): FeedPostDto?
    suspend fun updatePost(id: String, titleTr: String, summaryTr: String, titleEn: String, summaryEn: String): FeedPostDto
    suspend fun deletePost(id: String)
}
