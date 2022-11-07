package com.egsdevelopment.blackhawk.net.factories

import javax.inject.Inject
import kotlin.reflect.KClass

class ApiFactory @Inject constructor(
    private val retrofitFactory: RetrofitFactory
) {

    inline fun <reified T: Any> createApi(baseUrl: String): T {
        return createApi(baseUrl, T::class)
    }

    fun<T: Any> createApi(baseUrl: String, kClass: KClass<T>): T {
        return retrofitFactory.build(baseUrl).create(kClass.java)
    }
}