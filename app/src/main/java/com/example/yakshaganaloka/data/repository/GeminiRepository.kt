package com.example.yakshaganaloka.data.repository

import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GeminiRepository @Inject constructor() {

    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = com.example.yakshaganaloka.BuildConfig.GEMINI_API_KEY
    )

    suspend fun explainDialogue(prasangaName: String, transcript: String): String = withContext(Dispatchers.IO) {
        val prompt = """
            System: You are a Yakshagana scholar. When given a dialogue from a Yakshagana performance, explain its cultural and narrative significance in simple, accessible language for a modern audience. Be respectful and educational. Maximum 80 words. Output as plain text.
            
            User: Explain the significance of this dialogue from the Prasanga "$prasangaName":
            "$transcript"
        """.trimIndent()

        try {
            val response = generativeModel.generateContent(prompt)
            response.text ?: "No explanation available."
        } catch (e: Exception) {
            "Error generating explanation: ${e.message}"
        }
    }
}
