package com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.ListAlt
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qless.fixmate_homerepairandmaintainancemanagemenet.data.TechnicianRepository
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.models.FeaturedTechnician

private val HomeBlue = Color(0xFF1565C0)
private val BrandGreen = Color(0xFF2E7D32)
private val Background = Color(0xFFF4F7FC)
private val CardBg = Color.White

data class ServiceCategory(
    val title: String,
    val emoji: String,
    val color: Color
)

data class RepairRequest(
    val id: String,
    val serviceName: String,
    val technicianName: String,
    val date: String,
    val timeSlot: String,
    val status: String,
    val statusBgColor: Color,
    val statusTextColor: Color
)

@Composable
fun HomeScreen(
    userName: String = "Customer",
    onLogout: () -> Unit = {},
    onServiceSelected: (String) -> Unit = {},
    onRequestMaintenanceClick: () -> Unit = {},
    onRepairDetailClick: (RepairRequest) -> Unit = {},
    onRegisterTechnicianClick: () -> Unit = {}
) {
    val currentContext = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }

    var bookingServiceTarget by remember { mutableStateOf<String?>(null) }
    var bookingDate by remember { mutableStateOf("Tomorrow at 10:00 AM") }
    var bookingNotes by remember { mutableStateOf("") }
    var showBookingConfirmationDialog by remember { mutableStateOf(false) }

    var selectedTechnicianForDetail by remember { mutableStateOf<FeaturedTechnician?>(null) }

    val categories = remember {
        listOf(
            ServiceCategory("Plumbing", "🔧", Color(0xFFE3F2FD)),
            ServiceCategory("Electrical", "⚡", Color(0xFFFFF8E1)),
            ServiceCategory("AC Repair", "❄️", Color(0xFFE0F7FA)),
            ServiceCategory("Cleaning", "🧹", Color(0xFFF3E5F5)),
            ServiceCategory("Painting", "🎨", Color(0xFFFBE9E7)),
            ServiceCategory("Carpentry", "🔨", Color(0xFFEFEBE9))
        )
    }

    // Load technicians dynamically from Local Storage (SharedPreferences)!
    val technicians = remember(selectedTab) {
        TechnicianRepository.getTechnicians(currentContext)
    }

    val filteredTechnicians = remember(searchQuery, technicians) {
        if (searchQuery.isBlank()) {
            technicians
        } else {
            technicians.filter {
                it.name.contains(searchQuery, ignoreCase = true) ||
                        it.service.contains(searchQuery, ignoreCase = true) ||
                        it.location.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    val recentRequests = remember {
        mutableStateListOf(
            RepairRequest(
                id = "#FX-1092",
                serviceName = "Toilet Water Leaking",
                technicianName = "Alex Johnson",
                date = "Dec 08 • Tuesday",
                timeSlot = "10:00 AM - 2:00 PM",
                status = "In Progress",
                statusBgColor = Color(0xFFFFF3E0),
                statusTextColor = Color(0xFFE65100)
            ),
            RepairRequest(
                id = "#FX-1088",
                serviceName = "AC Filter & Gas Check",
                technicianName = "David Miller",
                date = "Yesterday",
                timeSlot = "10:00 AM",
                status = "Completed",
                statusBgColor = Color(0xFFE8F5E9),
                statusTextColor = Color(0xFF2E7D32)
            )
        )
    }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home", fontSize = 12.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = HomeBlue,
                        selectedTextColor = HomeBlue,
                        indicatorColor = Color(0xFFE3F2FD)
                    )
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.AutoMirrored.Filled.ListAlt, contentDescription = "Bookings") },
                    label = { Text("Bookings", fontSize = 12.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = HomeBlue,
                        selectedTextColor = HomeBlue,
                        indicatorColor = Color(0xFFE3F2FD)
                    )
                )

                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.Build, contentDescription = "Services") },
                    label = { Text("Services", fontSize = 12.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = HomeBlue,
                        selectedTextColor = HomeBlue,
                        indicatorColor = Color(0xFFE3F2FD)
                    )
                )

                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile", fontSize = 12.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = HomeBlue,
                        selectedTextColor = HomeBlue,
                        indicatorColor = Color(0xFFE3F2FD)
                    )
                )
            }
        }
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = Background
        ) {
            when (selectedTab) {
                0 -> HomeTabContent(
                    userName = userName,
                    searchQuery = searchQuery,
                    onSearchQueryChange = { searchQuery = it },
                    categories = categories,
                    recentRequests = recentRequests,
                    technicians = filteredTechnicians,
                    onLogout = onLogout,
                    onRequestMaintenanceClick = onRequestMaintenanceClick,
                    onRepairDetailClick = onRepairDetailClick,
                    onBookClick = { serviceName ->
                        bookingServiceTarget = serviceName
                        showBookingConfirmationDialog = true
                    },
                    onTechnicianClick = { tech ->
                        selectedTechnicianForDetail = tech
                    },
                    onRegisterTechnicianClick = onRegisterTechnicianClick
                )

                1 -> BookingsTabContent(
                    recentRequests = recentRequests,
                    onRepairDetailClick = onRepairDetailClick
                )

                2 -> ServicesTabContent(
                    categories = categories,
                    onCategoryClick = { serviceName ->
                        bookingServiceTarget = serviceName
                        showBookingConfirmationDialog = true
                    }
                )

                3 -> ProfileTabContent(
                    userName = userName,
                    onLogout = onLogout,
                    onRegisterTechnicianClick = onRegisterTechnicianClick
                )
            }
        }
    }

    if (showBookingConfirmationDialog && bookingServiceTarget != null) {
        AlertDialog(
            onDismissRequest = { showBookingConfirmationDialog = false },
            title = { Text("Schedule ${bookingServiceTarget} Service", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    Text("Selected Service: ${bookingServiceTarget}", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = HomeBlue)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Choose Preferred Date/Time:", fontSize = 13.sp)
                    OutlinedTextField(
                        value = bookingDate,
                        onValueChange = { bookingDate = it },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Issue Notes for Technician:", fontSize = 13.sp)
                    OutlinedTextField(
                        value = bookingNotes,
                        onValueChange = { bookingNotes = it },
                        placeholder = { Text("e.g. Water leak under bathroom sink") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        recentRequests.add(
                            0,
                            RepairRequest(
                                id = "#FX-${(1100..9999).random()}",
                                serviceName = bookingServiceTarget!!,
                                technicianName = "Assigned Pro Technician",
                                date = "Just now",
                                timeSlot = bookingDate,
                                status = "Scheduled",
                                statusBgColor = Color(0xFFE3F2FD),
                                statusTextColor = Color(0xFF1565C0)
                            )
                        )
                        onServiceSelected(bookingServiceTarget!!)
                        showBookingConfirmationDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = HomeBlue)
                ) {
                    Text("Confirm Booking")
                }
            },
            dismissButton = {
                TextButton(onClick = { showBookingConfirmationDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Public Technician Profile & Direct Connection Dialog
    if (selectedTechnicianForDetail != null) {
        val tech = selectedTechnicianForDetail!!
        AlertDialog(
            onDismissRequest = { selectedTechnicianForDetail = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = tech.emoji, fontSize = 34.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = tech.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            if (tech.isVerified) {
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = "Verified",
                                    tint = BrandGreen,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                        Text(text = "${tech.service} Specialist", fontSize = 13.sp, color = Color.Gray)
                    }
                }
            },
            text = {
                Column {
                    Text(
                        text = tech.bio,
                        fontSize = 13.sp,
                        color = Color(0xFF263238)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFF4F7FC))
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Hourly Rate", fontSize = 11.sp, color = Color.Gray)
                            Text(tech.price, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = HomeBlue)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Experience", fontSize = 11.sp, color = Color.Gray)
                            Text("${tech.experienceYears} Yrs", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Rating", fontSize = 11.sp, color = Color.Gray)
                            Text(tech.rating, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFFF57F17))
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Total Jobs", fontSize = 11.sp, color = Color.Gray)
                            Text("${tech.totalJobs}", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    if (tech.phone.isNotEmpty()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Phone, contentDescription = null, tint = BrandGreen, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = tech.phone, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }

                    if (tech.location.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = tech.location, fontSize = 13.sp, color = Color.Gray)
                        }
                    }
                }
            },
            confirmButton = {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            if (tech.phone.isNotEmpty()) {
                                val intent = Intent(Intent.ACTION_DIAL).apply {
                                    data = Uri.parse("tel:${tech.phone}")
                                }
                                currentContext.startActivity(intent)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandGreen)
                    ) {
                        Text("📞 Call Pro")
                    }

                    Button(
                        onClick = {
                            selectedTechnicianForDetail = null
                            bookingServiceTarget = tech.service
                            showBookingConfirmationDialog = true
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = HomeBlue)
                    ) {
                        Text("📅 Book")
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedTechnicianForDetail = null }) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
private fun HomeTabContent(
    userName: String,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    categories: List<ServiceCategory>,
    recentRequests: List<RepairRequest>,
    technicians: List<FeaturedTechnician>,
    onLogout: () -> Unit,
    onRequestMaintenanceClick: () -> Unit,
    onRepairDetailClick: (RepairRequest) -> Unit,
    onBookClick: (String) -> Unit,
    onTechnicianClick: (FeaturedTechnician) -> Unit,
    onRegisterTechnicianClick: () -> Unit
) {
    val currentContext = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        // Welcome Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(HomeBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = Color.White
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Hello, $userName 👋",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF263238)
                    )
                    Text(
                        text = "Need home repairs today?",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFFE8F5E9))
                        .clickable { onRegisterTechnicianClick() }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "Pro Register 👨‍🔧",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandGreen
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                IconButton(
                    onClick = onLogout,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0xFFFFEBEE))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                        contentDescription = "Logout",
                        tint = Color.Red
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = { Text("Search plumbing, electrical, technicians...") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = HomeBlue
                )
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Technician Registration Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onRegisterTechnicianClick() },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(BrandGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Badge, contentDescription = null, tint = Color.White)
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text("Are you a Skilled Technician?", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                    Text("Register your profile & connect with local homeowners", fontSize = 12.sp, color = Color(0xFF2E7D32))
                }

                Text("Join Pro →", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = BrandGreen)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Request Maintenance Banner
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardBg),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Maintenance Requests",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandGreen
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "For household issues needing quick technician visit, submit a request below.",
                    fontSize = 13.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = onRequestMaintenanceClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandGreen)
                ) {
                    Text(
                        text = "Request Maintenance",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Service Categories Section
        Text(
            text = "Service Categories",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF263238)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column {
            categories.chunked(3).forEach { rowCategories ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowCategories.forEach { category ->
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .height(95.dp)
                                .clickable { onBookClick(category.title) },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = category.color)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(text = category.emoji, fontSize = 28.sp)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = category.title,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFF263238)
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Registered Technicians Directory Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Public Technicians (${technicians.size})",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF263238)
                )
                Text(
                    text = "Tap any technician to call or view public profile",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            TextButton(onClick = onRegisterTechnicianClick) {
                Text("+ Join Network", fontWeight = FontWeight.Bold, color = BrandGreen)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        technicians.forEach { tech ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
                    .clickable { onTechnicianClick(tech) },
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = CardBg),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = tech.emoji, fontSize = 34.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = tech.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF263238)
                                )
                                if (tech.isVerified) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(
                                        Icons.Default.CheckCircle,
                                        contentDescription = "Verified",
                                        tint = BrandGreen,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                            Text(
                                text = "${tech.service} • ${tech.location}",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Rating",
                                    tint = Color(0xFFFFB300),
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = tech.rating,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF263238)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = tech.price,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = HomeBlue
                                )
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        IconButton(
                            onClick = {
                                if (tech.phone.isNotEmpty()) {
                                    val intent = Intent(Intent.ACTION_DIAL).apply {
                                        data = Uri.parse("tel:${tech.phone}")
                                    }
                                    currentContext.startActivity(intent)
                                }
                            },
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFE8F5E9))
                        ) {
                            Icon(Icons.Default.Phone, contentDescription = "Call", tint = BrandGreen, modifier = Modifier.size(18.dp))
                        }

                        Button(
                            onClick = { onTechnicianClick(tech) },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = HomeBlue),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text("View", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BookingsTabContent(
    recentRequests: List<RepairRequest>,
    onRepairDetailClick: (RepairRequest) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "My Repair Bookings",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF263238)
        )
        Text(
            text = "Track your ongoing and past maintenance jobs",
            fontSize = 13.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(20.dp))

        recentRequests.forEach { request ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .clickable { onRepairDetailClick(request) },
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = CardBg),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = request.serviceName,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF263238)
                        )

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(request.statusBgColor)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = request.status,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = request.statusTextColor
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Booking ID: ${request.id}",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = "Technician: ${request.technicianName}",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.DateRange,
                            contentDescription = "Date",
                            tint = HomeBlue,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "${request.date} (${request.timeSlot})",
                            fontSize = 13.sp,
                            color = Color(0xFF263238)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ServicesTabContent(
    categories: List<ServiceCategory>,
    onCategoryClick: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "All Repair Services",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF263238)
        )
        Text(
            text = "Select a service category to schedule a technician",
            fontSize = 13.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(20.dp))

        categories.forEach { category ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .clickable { onCategoryClick(category.title) },
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = category.color)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = category.emoji, fontSize = 36.sp)
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(
                                text = category.title,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF263238)
                            )
                            Text(
                                text = "Verified experts available",
                                fontSize = 13.sp,
                                color = Color.Gray
                            )
                        }
                    }

                    Button(
                        onClick = { onCategoryClick(category.title) },
                        colors = ButtonDefaults.buttonColors(containerColor = HomeBlue),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Book Now")
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileTabContent(
    userName: String,
    onLogout: () -> Unit,
    onRegisterTechnicianClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .size(85.dp)
                .clip(CircleShape)
                .background(HomeBlue),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile",
                tint = Color.White,
                modifier = Modifier.size(50.dp)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = userName,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF263238)
        )

        Text(
            text = "FixMate Valued User",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Technician Registration Tile in Profile
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onRegisterTechnicianClick() },
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Badge, contentDescription = null, tint = BrandGreen, modifier = Modifier.size(28.dp))
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Register as Technician 👨‍🔧", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF1B5E20))
                    Text("Provide repair services to local customers", fontSize = 12.sp, color = Color(0xFF2E7D32))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = CardBg)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Saved Addresses", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = "Home: 123 Main Street, Suite 4B", fontSize = 13.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = "Payment Method", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = "Visa ending in **** 4242", fontSize = 13.sp, color = Color.Gray)
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
        ) {
            Text("Log Out", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(userName = "Alex")
}
