package dev.cjav.believe.errors

open class BelieveException(message: String? = null, cause: Throwable? = null) :
    RuntimeException(message, cause)
