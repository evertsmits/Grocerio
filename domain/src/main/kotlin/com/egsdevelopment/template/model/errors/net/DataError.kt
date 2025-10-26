package com.egsdevelopment.template.model.errors.net

sealed class DataError(
    override var message: String,
) : Throwable()

data class ResponseIsNullError(
    override var message: String,
) : DataError(message)

data class EmptyBodyError(
    override var message: String,
) : DataError(message)

data class UnknownError(
    override var message: String,
) : DataError(message)

// 400
data class BadRequestError(
    override var message: String,
) : DataError(message)

// 401
data class UnauthorizedError(
    override var message: String,
) : DataError(message)

// 402
data class PaymentRequiredError(
    override var message: String,
) : DataError(message)

// 403
data class ForbiddenError(
    override var message: String,
) : DataError(message)

// 404
data class NotFoundError(
    override var message: String,
) : DataError(message)

// 405
data class MethodNotAllowedError(
    override var message: String,
) : DataError(message)

// 406
data class NotAcceptableError(
    override var message: String,
) : DataError(message)

// 407
data class ProxyAuthenticationRequiredError(
    override var message: String,
) : DataError(message)

// 408
data class RequestTimeOutError(
    override var message: String,
) : DataError(message)

// 409
data class ConflictError(
    override var message: String,
) : DataError(message)

// 410
data class GoneError(
    override var message: String,
) : DataError(message)

// 411
data class LengthRequiredError(
    override var message: String,
) : DataError(message)

// 412
data class PreconditionFailedError(
    override var message: String,
) : DataError(message)

// 413
data class PayloadTooLargeError(
    override var message: String,
) : DataError(message)

// 414
data class UriTooLongError(
    override var message: String,
) : DataError(message)

// 415
data class UnsupportedMediaTypeError(
    override var message: String,
) : DataError(message)

// 416
data class RangeNotSatisfiableError(
    override var message: String,
) : DataError(message)

// 417
data class ExpectationFailedError(
    override var message: String,
) : DataError(message)

// 418
data class ImATeapotError(
    override var message: String,
) : DataError(message)

// 421
data class MisdirectedRequestError(
    override var message: String,
) : DataError(message)

// 422
data class UnprocessableEntityError(
    override var message: String,
) : DataError(message)

// 423
data class LockedError(
    override var message: String,
) : DataError(message)

// 424
data class FailedDependencyError(
    override var message: String,
) : DataError(message)

// 425
data class TooEarlyError(
    override var message: String,
) : DataError(message)

// 426
data class UpgradeRequiredError(
    override var message: String,
) : DataError(message)

// 428
data class PreconditionRequiredError(
    override var message: String,
) : DataError(message)

// 429
data class TooManyRequestsError(
    override var message: String,
) : DataError(message)

// 431
data class RequestHeaderFieldsTooLargeError(
    override var message: String,
) : DataError(message)

// 451
data class UnavailableForLegalReasonsError(
    override var message: String,
) : DataError(message)

// 500
data class InternalServerError(
    override var message: String,
) : DataError(message)

// 501
data class NotImplementedError(
    override var message: String,
) : DataError(message)

// 502
data class BadGatewayError(
    override var message: String,
) : DataError(message)

// 503
data class ServiceUnavailableError(
    override var message: String,
) : DataError(message)

// 504
data class GatewayTimeoutError(
    override var message: String,
) : DataError(message)

// 505
data class HTTPVersionNotSupportedError(
    override var message: String,
) : DataError(message)

// 506
data class VariantAlsoNegotiatesError(
    override var message: String,
) : DataError(message)

// 507
data class InsufficientStorageError(
    override var message: String,
) : DataError(message)

// 508
data class LoopDetectedError(
    override var message: String,
) : DataError(message)

// 510
data class NotExtendedError(
    override var message: String,
) : DataError(message)

// 511
data class NetworkAuthenticationRequiredError(
    override var message: String,
) : DataError(message)
