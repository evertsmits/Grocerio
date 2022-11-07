package com.egsdevelopment.blackhawk.net.factories

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import okhttp3.Cache
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class OkHttpFactory @Inject constructor(
    @ApplicationContext private val context: Context
) {

    private companion object {
        const val MAX_CACHE_SIZE = 10 * 1024 * 1024L
        const val NETWORK_TIMEOUT = 30
    }

    fun build(): OkHttpClient {
        val builder = OkHttpClient.Builder()
            .cache(Cache(context.cacheDir, MAX_CACHE_SIZE))
            .connectTimeout(NETWORK_TIMEOUT.toLong(), TimeUnit.SECONDS)
            .readTimeout(NETWORK_TIMEOUT.toLong(), TimeUnit.SECONDS)
            .writeTimeout(NETWORK_TIMEOUT.toLong(), TimeUnit.SECONDS)

        return builder.build()
    }
}