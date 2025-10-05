package com.egsdevelopment.grocerio.net.response

import com.egsdevelopment.grocerio.errors.net.BadGatewayError
import com.egsdevelopment.grocerio.errors.net.BadRequestError
import com.egsdevelopment.grocerio.errors.net.ConflictError
import com.egsdevelopment.grocerio.errors.net.EmptyBodyError
import com.egsdevelopment.grocerio.errors.net.ExpectationFailedError
import com.egsdevelopment.grocerio.errors.net.FailedDependencyError
import com.egsdevelopment.grocerio.errors.net.ForbiddenError
import com.egsdevelopment.grocerio.errors.net.GatewayTimeoutError
import com.egsdevelopment.grocerio.errors.net.GoneError
import com.egsdevelopment.grocerio.errors.net.HTTPVersionNotSupportedError
import com.egsdevelopment.grocerio.errors.net.ImATeapotError
import com.egsdevelopment.grocerio.errors.net.InsufficientStorageError
import com.egsdevelopment.grocerio.errors.net.InternalServerError
import com.egsdevelopment.grocerio.errors.net.LengthRequiredError
import com.egsdevelopment.grocerio.errors.net.LockedError
import com.egsdevelopment.grocerio.errors.net.LoopDetectedError
import com.egsdevelopment.grocerio.errors.net.MethodNotAllowedError
import com.egsdevelopment.grocerio.errors.net.MisdirectedRequestError
import com.egsdevelopment.grocerio.errors.net.NetworkAuthenticationRequiredError
import com.egsdevelopment.grocerio.errors.net.NotAcceptableError
import com.egsdevelopment.grocerio.errors.net.NotExtendedError
import com.egsdevelopment.grocerio.errors.net.NotFoundError
import com.egsdevelopment.grocerio.errors.net.NotImplementedError
import com.egsdevelopment.grocerio.errors.net.PayloadTooLargeError
import com.egsdevelopment.grocerio.errors.net.PaymentRequiredError
import com.egsdevelopment.grocerio.errors.net.PreconditionFailedError
import com.egsdevelopment.grocerio.errors.net.PreconditionRequiredError
import com.egsdevelopment.grocerio.errors.net.ProxyAuthenticationRequiredError
import com.egsdevelopment.grocerio.errors.net.RangeNotSatisfiableError
import com.egsdevelopment.grocerio.errors.net.RequestHeaderFieldsTooLargeError
import com.egsdevelopment.grocerio.errors.net.RequestTimeOutError
import com.egsdevelopment.grocerio.errors.net.ResponseIsNullError
import com.egsdevelopment.grocerio.errors.net.ServiceUnavailableError
import com.egsdevelopment.grocerio.errors.net.TooEarlyError
import com.egsdevelopment.grocerio.errors.net.TooManyRequestsError
import com.egsdevelopment.grocerio.errors.net.UnauthorizedError
import com.egsdevelopment.grocerio.errors.net.UnavailableForLegalReasonsError
import com.egsdevelopment.grocerio.errors.net.UnknownError
import com.egsdevelopment.grocerio.errors.net.UnprocessableEntityError
import com.egsdevelopment.grocerio.errors.net.UnsupportedMediaTypeError
import com.egsdevelopment.grocerio.errors.net.UpgradeRequiredError
import com.egsdevelopment.grocerio.errors.net.UriTooLongError
import com.egsdevelopment.grocerio.errors.net.VariantAlsoNegotiatesError
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_400
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_401
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_402
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_403
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_404
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_405
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_406
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_407
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_408
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_409
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_410
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_411
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_412
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_413
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_414
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_415
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_416
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_417
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_418
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_421
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_422
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_423
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_424
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_425
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_426
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_428
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_429
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_431
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_451
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_500
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_501
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_502
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_503
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_504
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_505
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_506
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_507
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_508
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_510
import com.egsdevelopment.grocerio.net.models.HTTP_RESPONSE_STATUS_CODE_511
import retrofit2.Response
import javax.inject.Inject

class ResponseMapper @Inject constructor() {

    private companion object {
        const val TAG = "ResponseMapper"
        const val MESSAGE_POSTFIX = "error during fetching response"
    }

    fun <T> map(response: Response<T>?): Result<T> = when {
        response == null -> Result.failure(
            ResponseIsNullError(
                message = "$TAG response is null $MESSAGE_POSTFIX $response"
            )
        )

        response.isSuccessful -> response.body()?.let { Result.success(it) } ?: Result.failure(
            EmptyBodyError(
                message = "$TAG response.body was empty error $MESSAGE_POSTFIX $response"
            )
        )

        else -> {
            when (response.code()) {
                HTTP_RESPONSE_STATUS_CODE_400 -> Result.failure(
                    BadRequestError(
                        message = "$TAG bad request $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_401 -> Result.failure(
                    UnauthorizedError(
                        message = "$TAG unauthorized $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_402 -> Result.failure(
                    PaymentRequiredError(
                        message = "$TAG payment required $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_403 -> Result.failure(
                    ForbiddenError(
                        message = "$TAG forbidden $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_404 -> Result.failure(
                    NotFoundError(
                        message = "$TAG not found $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_405 -> Result.failure(
                    MethodNotAllowedError(
                        message = "$TAG method not allowed $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_406 -> Result.failure(
                    NotAcceptableError(
                        message = "$TAG not acceptable content $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_407 -> Result.failure(
                    ProxyAuthenticationRequiredError(
                        message = "$TAG proxy authentication required $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_408 -> Result.failure(
                    RequestTimeOutError(
                        message = "$TAG request timeout $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_409 -> Result.failure(
                    ConflictError(
                        message = "$TAG conflict $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_410 -> Result.failure(
                    GoneError(
                        message = "$TAG gone $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_411 -> Result.failure(
                    LengthRequiredError(
                        message = "$TAG length required $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_412 -> Result.failure(
                    PreconditionFailedError(
                        message = "$TAG precondition failed $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_413 -> Result.failure(
                    PayloadTooLargeError(
                        message = "$TAG payload too large $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_414 -> Result.failure(
                    UriTooLongError(
                        message = "$TAG uri too long $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_415 -> Result.failure(
                    UnsupportedMediaTypeError(
                        message = "$TAG unsupported media type $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_416 -> Result.failure(
                    RangeNotSatisfiableError(
                        message = "$TAG range not satisfiable $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_417 -> Result.failure(
                    ExpectationFailedError(
                        message = "$TAG expectation failed $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_418 -> Result.failure(
                    ImATeapotError(
                        message = "$TAG I am a teapot $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_421 -> Result.failure(
                    MisdirectedRequestError(
                        message = "$TAG misdirected request $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_422 -> Result.failure(
                    UnprocessableEntityError(
                        message = "$TAG unprocessable entity $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_423 -> Result.failure(
                    LockedError(
                        message = "$TAG locked $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_424 -> Result.failure(
                    FailedDependencyError(
                        message = "$TAG failed dependency $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_425 -> Result.failure(
                    TooEarlyError(
                        message = "$TAG too early $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_426 -> Result.failure(
                    UpgradeRequiredError(
                        message = "$TAG upgrade required $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_428 -> Result.failure(
                    PreconditionRequiredError(
                        message = "$TAG precondition required $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_429 -> Result.failure(
                    TooManyRequestsError(
                        message = "$TAG too many requests $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_431 -> Result.failure(
                    RequestHeaderFieldsTooLargeError(
                        message = "$TAG request header fields too large $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_451 -> Result.failure(
                    UnavailableForLegalReasonsError(
                        message = "$TAG unavailable for legal reasons $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_500 -> Result.failure(
                    InternalServerError(
                        message = "$TAG internal server $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_501 -> Result.failure(
                    NotImplementedError(
                        message = "$TAG not implemented $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_502 -> Result.failure(
                    BadGatewayError(
                        message = "$TAG bad gateway $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_503 -> Result.failure(
                    ServiceUnavailableError(
                        message = "$TAG service unavailable $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_504 -> Result.failure(
                    GatewayTimeoutError(
                        message = "$TAG gateway timeout $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_505 -> Result.failure(
                    HTTPVersionNotSupportedError(
                        message = "$TAG http version not suppported $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_506 -> Result.failure(
                    VariantAlsoNegotiatesError(
                        message = "$TAG variant also negotiates $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_507 -> Result.failure(
                    InsufficientStorageError(
                        message = "$TAG insufficient storage $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_508 -> Result.failure(
                    LoopDetectedError(
                        message = "$TAG loop detected $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_510 -> Result.failure(
                    NotExtendedError(
                        message = "$TAG not extended $MESSAGE_POSTFIX $response"
                    )
                )

                HTTP_RESPONSE_STATUS_CODE_511 -> Result.failure(
                    NetworkAuthenticationRequiredError(
                        message = "$TAG network authentication $MESSAGE_POSTFIX $response"
                    )
                )

                else -> Result.failure(
                    UnknownError(
                        message = "$TAG unknown $MESSAGE_POSTFIX $response"
                    )
                )
            }
        }
    }
}