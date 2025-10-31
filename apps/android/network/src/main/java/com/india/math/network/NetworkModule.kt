package com.india.math.network

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.io.IOException

class RetryInterceptor(private val maxRetries: Int = 2) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        var attempt = 0
        var lastException: IOException? = null
        while (attempt <= maxRetries) {
            try {
                return chain.proceed(chain.request())
            } catch (e: IOException) {
                lastException = e
                attempt++
                if (attempt > maxRetries) break
            }
        }
        throw lastException ?: IOException("Unknown network error")
    }
}

object NetworkModule {
    fun provideClient(): OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(RetryInterceptor())
        .build()

    fun provideRetrofit(baseUrl: String): Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(provideClient())
        .addConverterFactory(MoshiConverterFactory.create())
        .build()

    fun provideSolverApi(baseUrl: String): SolverApi = provideRetrofit(baseUrl).create(SolverApi::class.java)
}


