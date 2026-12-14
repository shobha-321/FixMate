package com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens

import android.widget.Toast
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WorkHistory
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qless.fixmate_homerepairandmaintainancemanagemenet.data.TechnicianRepository
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.models.FeaturedTechnician
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val PrimaryBlue = Color(0xFF1565C0)
private val BrandGreen = Color(0xFF2E7D32)
private val Background = Color(0xFFF4F7FC)
private val TextDark = Color(0xFF1C274C)

@Composable
fun TechnicianRegistrationScreen(
    onRegistrationSuccess: (FeaturedTechnician) -> Unit = {},
    onBack: () -> Unit = {}
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var name by remember { mutableStateOf("") }
    var selectedService by remember { mutableStateOf("Plumbing") }
    var hourlyRate by remember { mutableStateOf("45") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var experienceYears by remember { mutableStateOf("5") }
    var location by remember { mutableStateOf("Downtown Metro") }
    var bio by remember { mutableStateOf("") }

    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    val serviceCategories = listOf(
        "Plumbing" to "🔧",
        "Electrical" to "⚡",
        "AC Repair" to "❄️",
        "Cleaning" to "🧹",
        "Painting" to "🎨",
        "Carpentry" to "🔨",
        "General Maintenance" to "🛠️"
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
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = PrimaryBlue
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFFE8F5E9))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "TECHNICIAN NETWORK",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandGreen
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Logo Badge
            Box(
                modifier = Modifier
                    .size(75.dp)
                    .clip(CircleShape)
                    .background(BrandGreen),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Badge,
                    contentDescription = "Pro Badge",
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Register as a Pro Technician 👨‍🔧",
                fontSize = 25.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextDark
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Connect with homeowners in your area & get direct repair jobs",
                fontSize = 13.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Form Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {

                    Text("Full Name", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it; errorMessage = null },
                        placeholder = { Text("e.g. Robert Vance") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = BrandGreen) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BrandGreen)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text("Primary Trade / Specialization", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                    Spacer(modifier = Modifier.height(8.dp))

                    // Service Selection Chips
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        val chunked = serviceCategories.chunked(2)
                        for (rowItems in chunked) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                for ((catTitle, catEmoji) in rowItems) {
                                    val isSelected = selectedService == catTitle
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(if (isSelected) BrandGreen else Color(0xFFF4F7FC))
                                            .clickable { selectedService = catTitle }
                                            .padding(vertical = 10.dp, horizontal = 12.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "$catEmoji $catTitle",
                                            fontSize = 12.sp,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                            color = if (isSelected) Color.White else TextDark
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Hourly Rate ($/hr)", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                            Spacer(modifier = Modifier.height(4.dp))
                            OutlinedTextField(
                                value = hourlyRate,
                                onValueChange = { hourlyRate = it },
                                placeholder = { Text("45") },
                                leadingIcon = { Icon(Icons.Default.AttachMoney, contentDescription = null, tint = BrandGreen) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BrandGreen)
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text("Experience (Years)", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                            Spacer(modifier = Modifier.height(4.dp))
                            OutlinedTextField(
                                value = experienceYears,
                                onValueChange = { experienceYears = it },
                                placeholder = { Text("5") },
                                leadingIcon = { Icon(Icons.Default.WorkHistory, contentDescription = null, tint = BrandGreen) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BrandGreen)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text("Phone Number (Public)", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it; errorMessage = null },
                        placeholder = { Text("+1 (555) 987-6543") },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = BrandGreen) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BrandGreen)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text("Email Address", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("robert@proservices.com") },
                        leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = BrandGreen) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BrandGreen)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text("Service Location / Area", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = location,
                        onValueChange = { location = it },
                        placeholder = { Text("e.g. Metro Area & Suburbs") },
                        leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null, tint = BrandGreen) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BrandGreen)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text("Bio & Specialization Description", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = TextDark)
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = bio,
                        onValueChange = { bio = it },
                        placeholder = { Text("Describe your expertise, certifications, and types of repairs you handle...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = BrandGreen)
                    )

                    if (errorMessage != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = errorMessage!!,
                            color = Color(0xFFD32F2F),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            when {
                                name.isBlank() -> errorMessage = "Please enter your full name"
                                phone.isBlank() -> errorMessage = "Please enter your public phone number"
                                else -> {
                                    isLoading = true
                                    errorMessage = null
                                    scope.launch {
                                        delay(1000)
                                        val exp = experienceYears.toIntOrNull() ?: 3
                                        val rateFormatted = if (hourlyRate.startsWith("$")) hourlyRate else "$${hourlyRate}/hr"
                                        val emojiForService = serviceCategories.firstOrNull { it.first == selectedService }?.second ?: "👨‍🔧"

                                        val newTech = FeaturedTechnician(
                                            id = "TECH-${(1000..9999).random()}",
                                            name = name.trim(),
                                            service = selectedService,
                                            rating = "5.0 ★",
                                            price = rateFormatted,
                                            phone = phone.trim(),
                                            email = email.trim(),
                                            experienceYears = exp,
                                            totalJobs = 1,
                                            emoji = emojiForService,
                                            bio = bio.ifBlank { "Certified $selectedService specialist with $exp years of experience." },
                                            location = location.ifBlank { "Metro Area" },
                                            isVerified = true,
                                            isAvailable = true
                                        )

                                        // Store in Local SharedPreferences Storage permanently!
                                        TechnicianRepository.registerTechnician(context, newTech)
                                        isLoading = false

                                        Toast.makeText(
                                            context,
                                            "Registered successfully! Your profile is now live for public customers.",
                                            Toast.LENGTH_LONG
                                        ).show()

                                        onRegistrationSuccess(newTech)
                                    }
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = BrandGreen),
                        enabled = !isLoading
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                color = Color.White,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text(
                                text = "Register & Connect to Public",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Trust highlights
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = BrandGreen, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Instant Visibility in Local Storage", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = BrandGreen)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Your profile will be saved to device local storage and displayed to all customers looking for $selectedService.",
                        fontSize = 11.sp,
                        color = Color(0xFF1B5E20)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TechnicianRegistrationScreenPreview() {
    TechnicianRegistrationScreen()
}
