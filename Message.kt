package com.xiaosong.student_041058923.cst8410_lab1

import androidx.compose.runtime.mutableStateListOf

enum class MessageType {
    SEND,
    RECEIVE
}

data class Message(
    val id: Int,
    val text: String,
    val type: MessageType
)

object MessageRepository {
    private var nextId = 0
    val messages = mutableStateListOf<Message>()

    fun addMessage(text: String, type: MessageType) {
        messages.add(Message(nextId++, text, type))
    }
}
