package org.sopt.play.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BaseResponse<T>(
    @SerialName("isSuccess") val isSuccess: Boolean,
    @SerialName("code") val code: String,
    @SerialName("message") val message: String,
    @SerialName("data") val data: T? = null,
)

fun BaseResponse<*>.requireSuccess() {
    if (!isSuccess) throw ServerResponseException(code = code, message = message)
}

fun <T> BaseResponse<T>.requireData(): T {
    requireSuccess()
    return data ?: throw ServerResponseException(code = code, message = "응답 데이터가 비어 있어요.")
}
