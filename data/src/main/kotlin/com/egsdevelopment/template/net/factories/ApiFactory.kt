package com.egsdevelopment.template.net.factories

import retrofit2.Retrofit
import javax.inject.Inject
import kotlin.reflect.KClass

class ApiFactory @Inject constructor(
    private val retrofit: Retrofit
) {

    fun <T : Any> createApi(kClass: KClass<T>): T {
        return retrofit.create(kClass.java)
    }
}