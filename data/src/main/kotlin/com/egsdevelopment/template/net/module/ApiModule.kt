package com.egsdevelopment.template.net.module

import com.egsdevelopment.template.net.DataConfig.BASE_URL
import com.egsdevelopment.template.net.factories.OkHttpFactory
import com.egsdevelopment.template.net.factories.RetrofitFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ApiModule {

    @Provides
    @Singleton
    fun provideOkHttp(factory: OkHttpFactory): OkHttpClient = factory.build()

    @Provides
    @Singleton
    fun provideRetrofit(factory: RetrofitFactory): Retrofit = factory.build(BASE_URL)
}