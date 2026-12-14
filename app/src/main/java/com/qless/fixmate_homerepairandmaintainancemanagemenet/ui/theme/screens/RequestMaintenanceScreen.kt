package com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val BrandGreen = Color(0xFF2E7D32)
private val Background = Color(0xFFF4F7FC)
private val CardBg = Color.White

@Composable
fun RequestMaintenanceScreen(
    onBack: () -> Unit = {},
    onRequestSubmitted: (RepairRequest) -> Unit = {}
) {
    var selectedLocation by remember { mutableStateOf("Bathroom") }
    var selectedItem by remember { mutableStateOf("Toilet") }
    var selectedIssue by remember { mutableStateOf("Leaking") }

    var description by remember {
        mutableStateOf("Water is leaking all over the floor. It smells bad. There is no sound coming from the toilet.")
    }

    val photoList = remember {
        mutableStateListOf(
            "🚽 Leaking Base Photo",
            "💧 Floor Water Photo"
        )
    }

    var q1Answer by remember { mutableStateOf("No") }
    var q2Answer by remember { mutableStateOf("Yes") }
    var q3Answer by remember { mutableStateOf("No") }

    var selectedDate by remember { mutableStateOf("Dec 08 • Tuesday, 10:00 AM - 2:00 PM") }

    var isSubmitting by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val locations = listOf("Bathroom", "Kitchen", "Living Room", "Bedroom", "Exterior")
    val itemsMap = mapOf(
        "Bathroom" to listOf("Toilet", "Sink", "Shower", "Drain"),
        "Kitchen" to listOf("Sink", "Disposal", "Refrigerator", "Dishwasher"),
        "Living Room" to listOf("AC Unit", "Light Switch", "Ceiling Fan", "Window"),
        "Bedroom" to listOf("Light Switch", "Door Lock", "Window", "Outlet"),
        "Exterior" to listOf("Roof", "Gutters", "Garage Door", "Patio")
    )
    val issuesMap = mapOf(
        "Toilet" to listOf("Leaking", "Clogged", "Running Non-stop", "Loose Handle"),
        "Sink" to listOf("Pipe Leak", "Clogged Drain", "Low Pressure", "Faucet Broken"),
        "AC Unit" to listOf("Not Cooling", "Making Noise", "Water Leak", "No Power"),
        "Default" to listOf("Leaking", "Broken", "Not Working", "Needs Inspection")
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            // Header Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = BrandGreen
                    )
                }

                Text(
                    text = "Request Maintenance",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF263238)
                )

                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Cancel",
                        tint = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Breadcrumb Banner Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Category:",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandGreen
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "$selectedLocation > $selectedItem > $selectedIssue",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF1B5E20)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Select Category & Problem Details
            Text(
                text = "Select Problem Area",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF263238)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Location Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                locations.take(4).forEach { loc ->
                    val isSelected = loc == selectedLocation
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (isSelected) BrandGreen else Color.White)
                            .border(
                                width = 1.dp,
                                color = if (isSelected) BrandGreen else Color.LightGray,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable {
                                selectedLocation = loc
                                selectedItem = (itemsMap[loc] ?: listOf("Item")).first()
                                selectedIssue = (issuesMap[selectedItem] ?: issuesMap["Default"]!!).first()
                            }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = loc,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) Color.White else Color.DarkGray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Element Chips
            val currentItems = itemsMap[selectedLocation] ?: listOf("General")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                currentItems.forEach { item ->
                    val isSelected = item == selectedItem
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (isSelected) Color(0xFFC8E6C9) else Color.White)
                            .border(
                                width = 1.dp,
                                color = if (isSelected) BrandGreen else Color.LightGray,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable {
                                selectedItem = item
                                selectedIssue = (issuesMap[item] ?: issuesMap["Default"]!!).first()
                            }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = item,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) BrandGreen else Color.DarkGray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Description Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Description",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF263238)
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit",
                        tint = BrandGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Edit",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandGreen
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                placeholder = { Text("Describe the issue in detail...") }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Attachments Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Attachments",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF263238)
                )

                TextButton(onClick = {
                    photoList.add("📸 Photo #${photoList.size + 1}")
                }) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add",
                        tint = BrandGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Add photos",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandGreen
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                photoList.forEachIndexed { index, photoName ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(85.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = CardBg),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(text = photoName, fontSize = 11.sp, color = Color.DarkGray)
                            }

                            IconButton(
                                onClick = { photoList.removeAt(index) },
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .size(24.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Remove photo",
                                    tint = Color.Red,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Troubleshoot Questions Section
            Text(
                text = "Troubleshoot Questions",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF263238)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = CardBg),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Are there any large objects backing up the toilet?",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF263238)
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = q1Answer == "Yes",
                            onClick = { q1Answer = "Yes" },
                            colors = RadioButtonDefaults.colors(selectedColor = BrandGreen)
                        )
                        Text("Yes", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(20.dp))
                        RadioButton(
                            selected = q1Answer == "No",
                            onClick = { q1Answer = "No" },
                            colors = RadioButtonDefaults.colors(selectedColor = BrandGreen)
                        )
                        Text("No", fontSize = 14.sp)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Is the water main valve turned off?",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF263238)
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = q2Answer == "Yes",
                            onClick = { q2Answer = "Yes" },
                            colors = RadioButtonDefaults.colors(selectedColor = BrandGreen)
                        )
                        Text("Yes", fontSize = 14.sp)
                        Spacer(modifier = Modifier.width(20.dp))
                        RadioButton(
                            selected = q2Answer == "No",
                            onClick = { q2Answer = "No" },
                            colors = RadioButtonDefaults.colors(selectedColor = BrandGreen)
                        )
                        Text("No", fontSize = 14.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Scheduled Visit Time Slot Section
            Text(
                text = "Preferred Visit Time",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF263238)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "🗓️ $selectedDate",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E20)
                        )
                        Text(
                            text = "Technician will arrive within window",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Selected",
                        tint = BrandGreen
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Prominent Submit Button
            Button(
                onClick = {
                    isSubmitting = true
                    scope.launch {
                        delay(1200)
                        isSubmitting = false
                        val newId = "#FX-${(2000..9999).random()}"
                        val newRequest = RepairRequest(
                            id = newId,
                            serviceName = "$selectedItem $selectedIssue",
                            technicianName = "Assigned Technician",
                            date = "Dec 08 • Tuesday",
                            timeSlot = "10:00 AM - 2:00 PM",
                            status = "In Progress",
                            statusBgColor = Color(0xFFFFF3E0),
                            statusTextColor = Color(0xFFE65100)
                        )
                        onRequestSubmitted(newRequest)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandGreen),
                enabled = !isSubmitting
            ) {
                if (isSubmitting) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        text = "Submit Request",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RequestMaintenanceScreenPreview() {
    RequestMaintenanceScreen()
}
