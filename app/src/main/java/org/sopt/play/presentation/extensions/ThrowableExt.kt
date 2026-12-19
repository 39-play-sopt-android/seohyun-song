package org.sopt.play.presentation.extensions

import org.sopt.play.data.model.DataException

fun Throwable.userMessageOr(fallback: String): String =
    (this as? DataException)?.userMessage ?: fallback
