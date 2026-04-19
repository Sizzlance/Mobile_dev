package com.example.task3

import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface MyApiService {
    @POST("items/create")
    suspend fun createItem(@Body request: CreateElementRequest): Response<Unit>

    @Multipart
    @POST("files/upload")
    suspend fun uploadPhoto(@Part file: MultipartBody.Part): Response<Unit>
}