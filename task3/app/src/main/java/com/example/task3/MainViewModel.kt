package com.example.task3

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.MediaType.Companion.toMediaTypeOrNull

class MainViewModel : ViewModel() {

    fun sendData() {
        val myData = CreateElementRequest("token_123", "quest_5", 1, "Hello Server!")

        viewModelScope.launch {
            try {
                val result = NetworkClient.service.createItem(myData)
                if (result.isSuccessful) {
                    println("Ура! Данные на сервере")
                }
            } catch (e: Exception) {
                println("Ошибка сети: ${e.message}")
            }
        }
    }

    fun uploadImage(imageBytes: ByteArray) {
        viewModelScope.launch {
            try {
                val mediaType = "image/jpeg".toMediaTypeOrNull()
                val requestFile = RequestBody.create(mediaType, imageBytes)
                val body = MultipartBody.Part.createFormData("photo", "my_image.jpg", requestFile)

                val result = NetworkClient.service.uploadPhoto(body)
                if (result.isSuccessful) {
                    println("Картинка успешно улетела!")
                }
            } catch (e: Exception) {
                println("Ошибка при загрузке фото: ${e.message}")
            }
        }
    }
}