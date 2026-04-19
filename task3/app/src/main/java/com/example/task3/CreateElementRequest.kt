package com.example.task3

data class CreateElementRequest(
    val access_token: String,
    val quest_id: String,
    val type: Int,
    val content: String
)