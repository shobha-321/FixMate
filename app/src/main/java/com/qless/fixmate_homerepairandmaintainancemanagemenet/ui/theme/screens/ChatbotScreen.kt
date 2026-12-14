package com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.models.ChatMessage

private val BrandBlue = Color(0xFF1565C0)
private val ChatBg = Color(0xFFF4F7FC)

@Composable
fun ChatbotScreen(
    onBack: () -> Unit = {},
    onBookSuggestedService: (String) -> Unit = {}
) {
    var inputText by remember { mutableStateOf("") }
    val messages = remember {
        mutableStateListOf(
            ChatMessage(
                id = "1",
                text = "Hello! I am your FixMate AI Assistant 🤖\nDescribe your household issue or tap a common quick fix below:",
                isUser = false,
                timestamp = "Just now"
            )
        )
    }

    val quickQuestions = listOf(
        "💧 Water leaking from sink pipe",
        "❄️ AC is blowing warm air",
        "⚡ Circuit breaker keeps tripping",
        "🚪 Door hinge is squeaking"
    )

    fun sendBotReply(userQuery: String) {
        val queryLower = userQuery.lowercase()
        val replyText: String
        val suggestedService: String?

        when {
            queryLower.contains("leak") || queryLower.contains("water") || queryLower.contains("pipe") || queryLower.contains("sink") -> {
                replyText = "💡 **Plumbing Diagnostic:**\n1. Locate & turn off the water shut-off valve under the sink.\n2. Wrap Teflon tape around loose pipe joints.\n3. If water continues gushing, you need an expert plumber immediately."
                suggestedService = "Plumbing"
            }
            queryLower.contains("ac") || queryLower.contains("cool") || queryLower.contains("warm") || queryLower.contains("air") -> {
                replyText = "💡 **AC Diagnostic:**\n1. Check if the air filter is blocked with dust.\n2. Ensure thermostat is set to Cool mode.\n3. Low refrigerant/gas or compressor issues require certified HVAC servicing."
                suggestedService = "AC Repair"
            }
            queryLower.contains("circuit") || queryLower.contains("breaker") || queryLower.contains("power") || queryLower.contains("switch") || queryLower.contains("electric") -> {
                replyText = "💡 **Electrical Diagnostic:**\n1. Unplug high-wattage appliances connected to that circuit.\n2. Reset the breaker switch at the main panel once.\n3. Do NOT force the switch if it trips again—this indicates a dangerous short circuit."
                suggestedService = "Electrical"
            }
            else -> {
                replyText = "💡 **FixMate Tip:**\nFor safety, avoid handling high-voltage wires or pressurized gas lines yourself. Our verified technicians can inspect and repair this today."
                suggestedService = "General Repair"
            }
        }

        messages.add(
            ChatMessage(
                id = System.currentTimeMillis().toString(),
                text = replyText,
                isUser = false,
                timestamp = "Just now",
                suggestedService = suggestedService
            )
        )
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = ChatBg
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
        ) {
            // Top Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = BrandBlue
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(BrandBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🤖", fontSize = 22.sp)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text = "FixMate AI Assistant",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF263238)
                        )
                        Text(
                            text = "Instant Troubleshooting & Advice",
                            fontSize = 12.sp,
                            color = Color(0xFF2E7D32)
                        )
                    }
                }
            }

            // Quick Question Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE3F2FD))
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Tap an issue: ",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandBlue
                )

                LazyRow(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(quickQuestions) { question ->
                        Surface(
                            onClick = {
                                messages.add(
                                    ChatMessage(
                                        id = System.currentTimeMillis().toString(),
                                        text = question,
                                        isUser = true,
                                        timestamp = "Just now"
                                    )
                                )
                                sendBotReply(question)
                            },
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White,
                            shadowElevation = 1.dp
                        ) {
                            Text(
                                text = question,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                color = BrandBlue
                            )
                        }
                    }
                }
            }

            // Message History
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages) { msg ->
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = if (msg.isUser) Alignment.End else Alignment.Start
                    ) {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (msg.isUser) BrandBlue else Color.White
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            modifier = Modifier.fillMaxWidth(0.85f)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = msg.text,
                                    fontSize = 14.sp,
                                    color = if (msg.isUser) Color.White else Color(0xFF263238)
                                )

                                if (msg.suggestedService != null && !msg.isUser) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Button(
                                        onClick = { onBookSuggestedService(msg.suggestedService) },
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Build,
                                            contentDescription = "Book",
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Book ${msg.suggestedService} Service", fontSize = 12.sp)
                                    }
                                }
                            }
                        }

                        Text(
                            text = msg.timestamp,
                            fontSize = 10.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(top = 2.dp, start = 4.dp, end = 4.dp)
                        )
                    }
                }
            }

            // Input Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("Ask chatbot e.g. How to fix leaking tap?") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(24.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.width(8.dp))

                IconButton(
                    onClick = {
                        if (inputText.isNotBlank()) {
                            val userMsg = inputText.trim()
                            messages.add(
                                ChatMessage(
                                    id = System.currentTimeMillis().toString(),
                                    text = userMsg,
                                    isUser = true,
                                    timestamp = "Just now"
                                )
                            )
                            inputText = ""
                            sendBotReply(userMsg)
                        }
                    },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(BrandBlue)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Send",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatbotScreenPreview() {
    ChatbotScreen()
}
