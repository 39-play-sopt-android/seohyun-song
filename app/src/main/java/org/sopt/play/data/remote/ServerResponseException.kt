package org.sopt.play.data.remote

/**
 * 서버 응답이 명세와 다를 때 던지는 예외
 *
 * ex) HTTP 200이지만 isSuccess = false인 경우, data가 있어야 하는데 null인 경우
 */
class ServerResponseException(
    val code: String,
    override val message: String,
) : Exception(message)
