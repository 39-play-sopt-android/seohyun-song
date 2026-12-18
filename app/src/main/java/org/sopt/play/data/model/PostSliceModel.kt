package org.sopt.play.data.model

import org.sopt.play.data.remote.dto.response.PostSliceResponseDto

data class PostSliceModel(
    val posts: List<PostModel>,
    val nextCursor: Long?,
    val hasNext: Boolean,
)

fun PostSliceResponseDto.toModel() = PostSliceModel(
    posts = posts.map { it.toModel() },
    nextCursor = nextCursor,
    hasNext = hasNext,
)
