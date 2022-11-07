package com.egsdevelopment.blackhawk.errors

sealed class DataError(
    override var message: String
): Throwable()

data class EmptyBodyError(
    override var message: String
): DataError(message)

data class UnknownError(
    override var message: String
): DataError(message)

//401
data class UnauthorizedError(
    override var message: String
): DataError(message)

//404
data class NotFoundError(
    override var message: String
): DataError(message)

//400
data class BadRequestError(
    override var message: String
): DataError(message)

//403
data class ForbiddenError(
    override var message: String
): DataError(message)

//405
data class MethodNotAllowedError(
    override var message: String
): DataError(message)

//406
data class NotAcceptableError(
    override var message: String
): DataError(message)
