package com.egsdevelopment.blackhawk.net.response

import com.egsdevelopment.blackhawk.errors.BadRequestError
import com.egsdevelopment.blackhawk.errors.EmptyBodyError
import com.egsdevelopment.blackhawk.errors.ForbiddenError
import com.egsdevelopment.blackhawk.errors.MethodNotAllowedError
import com.egsdevelopment.blackhawk.errors.NotAcceptableError
import com.egsdevelopment.blackhawk.errors.NotFoundError
import com.egsdevelopment.blackhawk.errors.UnauthorizedError
import com.egsdevelopment.blackhawk.errors.UnknownError
import retrofit2.Response
import javax.inject.Inject

class ResponseMapper @Inject constructor() {

    private companion object {
        const val TAG = "ResponseMapper"
    }

    fun <T> map(response: Response<T>): Result<T> = when {
        response.isSuccessful -> response.body()?.let { Result.success(it) } ?:
        Result.failure(
            EmptyBodyError(
                message = "$TAG response.body was empty for response $response"
            )
        )
        else -> {
            when (response.code()) {
                400 -> Result.failure(
                    BadRequestError(
                        message = "$TAG bad request error during fetching response $response"
                    )
                )
                403 -> Result.failure(
                    ForbiddenError(
                        message = "$TAG forbidden error during fetching response $response"
                    )
                )
                401 -> Result.failure(
                    UnauthorizedError(
                        message = "$TAG unauthorized error during fetching response $response"
                    )
                )
                404 -> Result.failure(
                    NotFoundError(
                        message = "$TAG not found error during fetching response $response"
                    )
                )
                405 -> Result.failure(
                    MethodNotAllowedError(
                        message = "$TAG method not allowed error during fetching response $response"
                    )
                )
                406 -> Result.failure(
                    NotAcceptableError(
                        message = "$TAG not acceptable content error during fetching response $response"
                    )
                )
                407 -> Result.failure(
                    Throwable()
                )
                408 -> Result.failure(
                    Throwable()
                )
                409 -> Result.failure(
                    Throwable()
                )
                410 -> Result.failure(
                    Throwable()
                )
                411 -> Result.failure(
                    Throwable()
                )
                412 -> Result.failure(
                    Throwable()
                )
                413 -> Result.failure(
                    Throwable()
                )
                414 -> Result.failure(
                    Throwable()
                )
                415 -> Result.failure(
                    Throwable()
                )
                416 -> Result.failure(
                    Throwable()
                )
                417 -> Result.failure(
                    Throwable()
                )
                418 -> Result.failure(
                    Throwable()
                )
                421 -> Result.failure(
                    Throwable()
                )
                422 -> Result.failure(
                    Throwable()
                )
                423 -> Result.failure(
                    Throwable()
                )
                424 -> Result.failure(
                    Throwable()
                )
                425 -> Result.failure(
                    Throwable()
                )
                426 -> Result.failure(
                    Throwable()
                )
                428 -> Result.failure(
                    Throwable()
                )
                429 -> Result.failure(
                    Throwable()
                )
                431 -> Result.failure(
                    Throwable()
                )
                451 -> Result.failure(
                    Throwable()
                )
                500 -> Result.failure(
                    Throwable()
                )
                501 -> Result.failure(
                    Throwable()
                )
                502 -> Result.failure(
                    Throwable()
                )
                503 -> Result.failure(
                    Throwable()
                )
                504 -> Result.failure(
                    Throwable()
                )
                505 -> Result.failure(
                    Throwable()
                )
                506 -> Result.failure(
                    Throwable()
                )
                507 -> Result.failure(
                    Throwable()
                )
                508 -> Result.failure(
                    Throwable()
                )
                510 -> Result.failure(
                    Throwable()
                )
                511 -> Result.failure(
                    Throwable()
                )
                else -> Result.failure(
                    UnknownError(
                        message = "$TAG unknown error during fetching response $response"
                    )
                )
            }
        }
    }
}