package com.egsdevelopment.blackhawk.net.factories

import com.squareup.moshi.Moshi
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Inject

class RetrofitFactory @Inject constructor(
    private val moshi: Moshi,
    private val okHttpClient: OkHttpClient
) {

    fun build(url: String): Retrofit {
        return Retrofit.Builder().run {
            baseUrl(url)
            addConverterFactory(MoshiConverterFactory.create(moshi))
            client(okHttpClient)
        }.build()
    }
}