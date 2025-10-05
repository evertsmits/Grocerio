package com.egsdevelopment.grocerio.net.module

import com.egsdevelopment.grocerio.net.DataConfig.BASE_URL
import com.egsdevelopment.grocerio.net.factories.ApiFactory
import com.egsdevelopment.grocerio.net.factories.OkHttpFactory
import com.egsdevelopment.grocerio.net.factories.RetrofitFactory
import com.egsdevelopment.grocerio.recipe.api.RecipeApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import java.util.Date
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

    @Provides
    fun provideRecipeApi(apiFactory: ApiFactory): RecipeApi = apiFactory.createApi(RecipeApi::class)
}