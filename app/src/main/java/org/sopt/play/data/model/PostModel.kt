package org.sopt.play.data.model

import org.sopt.play.data.remote.dto.response.PostResponseDto

data class PostModel(
    val id: Long,
    val title: String,
    val content: String,
    val author: String,
    val createdAt: String,
    val updatedAt: String,
)

fun PostResponseDto.toModel() = PostModel(
    id = id,
    title = title,
    content = content,
    author = author,
    createdAt = createdAt,
    updatedAt = updatedAt,
)
