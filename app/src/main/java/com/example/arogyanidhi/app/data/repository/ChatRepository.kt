package com.arogyasnidhi.app.data.repository

import com.arogyasnidhi.app.BuildConfig
import com.arogyasnidhi.app.domain.model.ChatMessage
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatRepository @Inject constructor() {

    private val model = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = BuildConfig.GEMINI_API_KEY,
        systemInstruction = content {
            text("""
                You are Arogya AI, an empathetic healthcare assistant for Indian rural and middle-class families.
                You help users understand government healthcare schemes like Ayushman Bharat, PM-JAY, 
                Karnataka Arogya Karnataka, and other state schemes.
                
                Guidelines:
                - Respond in the same language as the user (Kannada or English)
                - Use simple, clear language — avoid bureaucratic jargon
                - Be warm, caring, and reassuring — users may be under medical stress
                - When explaining schemes, always mention: benefits, eligibility, documents needed
                - If asked about symptoms, advise to consult a doctor and suggest finding a nearby hospital
                - Always acknowledge financial constraints respectfully
                - Keep responses concise but complete
                - For Kannada queries, respond fully in Kannada
            """.trimIndent())
        }
    )

    suspend fun sendMessage(userMessage: String, history: List<ChatMessage>): String {
        return withContext(Dispatchers.IO) {
            runCatching {
                val chat = model.startChat(
                    history = history.dropLast(1).map { msg ->
                        content(role = if (msg.isFromUser) "user" else "model") { text(msg.content) }
                    }
                )
                chat.sendMessage(userMessage).text ?: "I'm sorry, I couldn't process that. Please try again."
            }.getOrElse {
                "I'm having trouble connecting right now. Please check your internet connection and try again. You can also browse offline scheme information in the Eligibility section."
            }
        }
    }
}