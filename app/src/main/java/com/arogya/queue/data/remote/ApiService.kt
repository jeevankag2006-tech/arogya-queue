package com.arogya.queue.data.remote

import com.arogya.queue.data.remote.dto.PatientDto
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @POST("api/patients")
    suspend fun registerPatient(@Body patient: PatientDto): Response<ResponseBody>

    @GET("api/patients")
    suspend fun getPatients(): Response<List<PatientDto>>

    @POST("api/queue/token")
    suspend fun generateToken(@Body token: Map<String, String>): Response<ResponseBody>

    @GET("api/beds")
    suspend fun getBeds(): Response<List<Map<String, String>>>

    @PUT("api/beds/{id}/status")
    suspend fun updateBedStatus(@Path("id") id: String, @Body status: Map<String, String>): Response<ResponseBody>

    @GET("api/pharmacy/inventory")
    suspend fun getInventory(): Response<List<Map<String, String>>>

    @POST("api/sync")
    suspend fun syncEvent(@Body event: Map<String, String>): Response<ResponseBody>
}
