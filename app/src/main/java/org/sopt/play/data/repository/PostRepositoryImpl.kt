package org.sopt.play.data.repository

import kotlinx.coroutines.flow.first
import org.sopt.play.core.util.suspendRunCatching
import org.sopt.play.data.local.UserLocalDataSource
import org.sopt.play.data.model.PostSliceModel
import org.sopt.play.data.model.toModel
import org.sopt.play.data.remote.dto.request.CreatePostRequestDto
import org.sopt.play.data.remote.dto.request.UpdatePostRequestDto
import org.sopt.play.data.remote.requireData
import org.sopt.play.data.remote.requireSuccess
import org.sopt.play.data.remote.service.PostService

class PostRepositoryImpl(
    private val postService: PostService,
    private val userLocalDataSource: UserLocalDataSource,
) : PostRepository {

    override suspend fun getPosts(keyword: String?, cursor: Long?): Result<PostSliceModel> =
        suspendRunCatching {
            postService.getPosts(keyword = keyword, cursor = cursor)
                .requireData()
                .toModel()
        }

    override suspend fun createPost(title: String, content: String): Result<Unit> =
        suspendRunCatching {
            val author = userLocalDataSource.registeredName.first()
                ?: error("저장된 이름이 없어요.")
            postService.createPost(CreatePostRequestDto(title, content, author)).requireSuccess()
        }

    override suspend fun updatePost(postId: Long, title: String, content: String): Result<Unit> =
        suspendRunCatching {
            postService.updatePost(postId, UpdatePostRequestDto(title, content)).requireSuccess()
        }

    override suspend fun deletePost(postId: Long): Result<Unit> =
        suspendRunCatching {
            postService.deletePost(postId).requireSuccess()
        }
}
