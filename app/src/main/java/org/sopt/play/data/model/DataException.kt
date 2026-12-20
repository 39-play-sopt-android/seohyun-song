package org.sopt.play.data.model

/**
 * Repository가 실패를 UI로 넘길 때 사용하는 앱 공통 예외
 *
 * @param userMessage 사용자에게 그대로 보여줄 수 있는 메시지
 * @param cause 원래 발생한 예외
 */
class DataException(
    val userMessage: String?,
    cause: Throwable,
) : Exception(userMessage, cause)
