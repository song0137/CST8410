package com.xiaosong.student_041058923.cst8410_lab1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import com.xiaosong.student_041058923.cst8410_lab1.Message
import com.xiaosong.student_041058923.cst8410_lab1.MessageRepository
import com.xiaosong.student_041058923.cst8410_lab1.MessageType

@Composable
fun ChatPage(
    onMessageClick: (Message) -> Unit,
    modifier: Modifier = Modifier
) {
    var messageText by remember { mutableStateOf("") }
    val messages = MessageRepository.messages

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Top row with Send and Receive buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {
                    if (messageText.isNotBlank()) {
                        MessageRepository.addMessage(messageText, MessageType.SEND)
                        messageText = ""
                    }
                },
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0078D4),
                    contentColor = Color.White
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 0.dp,
                    pressedElevation = 0.dp
                ),
                modifier = Modifier.weight(1f)
            ) {
                Text("Send")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = {
                    if (messageText.isNotBlank()) {
                        MessageRepository.addMessage(messageText, MessageType.RECEIVE)
                        messageText = ""
                    }
                },
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0078D4),
                    contentColor = Color.White
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 0.dp,
                    pressedElevation = 0.dp
                ),
                modifier = Modifier.weight(1f)
            ) {
                Text("Receive")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // TextField for message input
        OutlinedTextField(
            value = messageText,
            onValueChange = { messageText = it },
            label = { Text("Enter message") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Message list
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(messages) { message ->
                MessageItem(
                    message = message,
                    onClick = { onMessageClick(message) }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun MessageItem(
    message: Message,
    onClick: () -> Unit
) {
    val alignment = if (message.type == MessageType.SEND) {
        Alignment.CenterStart
    } else {
        Alignment.CenterEnd
    }

    val backgroundColor = if (message.type == MessageType.SEND) {
        Color(0xFFDCF8C6) // Light green for sent
    } else {
        Color(0xFFE3E3E3) // Light gray for received
    }

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = alignment
    ) {
        Box(
            modifier = Modifier
                .background(backgroundColor)
                .clickable { onClick() }
                .padding(12.dp)
        ) {
            Text(text = message.text)
        }
    }
}
