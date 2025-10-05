package com.egsdevelopment.grocerio.net.factories

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import javax.inject.Inject

class RetrofitFactory @Inject constructor(
    private val okHttpClient: OkHttpClient
) {

    fun build(url: String): Retrofit {
        val json = Json {
            ignoreUnknownKeys = true
        }
        val contentType = "application/json".toMediaType()
        return Retrofit.Builder().run {
            baseUrl(url)
            addConverterFactory(json.asConverterFactory(contentType))
            client(okHttpClient)
        }.build()
    }
}