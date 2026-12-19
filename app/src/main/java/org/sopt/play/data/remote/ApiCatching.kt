package org.sopt.play.data.remote

import org.sopt.play.core.util.suspendRunCatching
import org.sopt.play.data.model.DataException

/**
 * 네트워크 호출용 runCatching
 * 실패하면 서버 메시지를 꺼내 DataException으로 감싸서 반환
 */
suspend inline fun <T> apiCatching(
    crossinline block: suspend () -> T
): Result<T> =
    suspendRunCatching(block).fold(
        onSuccess = { Result.success(it) },
        onFailure = { Result.failure(it.toDataException()) },
    )

fun Throwable.toDataException(): DataException =
    this as? DataException ?: DataException(userMessage = serverMessage(), cause = this)
