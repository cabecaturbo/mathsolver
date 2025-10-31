package com.india.math.network

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

data class SolveRequest(
    val problemText: String,
    val grade: String,
    val locale: String,
    val hints: Boolean = false,
    val deviceId: String? = null
)

data class Step(val hint: String, val expr: String)

data class SolveResponse(
    val steps: List<Step>,
    val finalAnswer: String,
    val topic: String,
    val confidence: Double,
    val explanations: List<String>
)

interface SolverApi {
    @POST("/solve")
    suspend fun solve(@Body request: SolveRequest): SolveResponse

    @POST("/health")
    suspend fun health(): Map<String, String>

    @GET("/packs")
    suspend fun packs(): List<Map<String, Any>>
}


