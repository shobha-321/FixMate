package com.qless.fixmate_homerepairandmaintainancemanagemenet

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.FixMate_HomeRepairAndMaintainanceManagemenetTheme
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens.HomeScreen
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens.LoginScreen
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens.RepairDetailScreen
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens.RepairRequest
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens.RequestMaintenanceScreen
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens.SignUpScreen
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens.TechnicianRegistrationScreen
import com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.screens.WelcomeScreen

sealed class Screen {
    object Welcome : Screen()
    object Login : Screen()
    object SignUp : Screen()
    object TechnicianRegistration : Screen()
    data class Home(val userName: String) : Screen()
    data class RequestMaintenance(val userName: String) : Screen()
    data class RepairDetail(val request: RepairRequest, val userName: String) : Screen()
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            FixMate_HomeRepairAndMaintainanceManagemenetTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var currentScreen by remember { mutableStateOf<Screen>(Screen.Welcome) }

                    Crossfade(targetState = currentScreen, label = "screen_transition") { screen ->
                        when (screen) {
                            is Screen.Welcome -> {
                                WelcomeScreen(
                                    onGetStarted = { currentScreen = Screen.Login },
                                    onRegisterTechnician = { currentScreen = Screen.TechnicianRegistration }
                                )
                            }
                            is Screen.Login -> {
                                LoginScreen(
                                    onLoginSuccess = { userEmail ->
                                        val displayName = userEmail.substringBefore("@").capitalizeFirstLetter()
                                        Toast.makeText(
                                            this@MainActivity,
                                            "Welcome back, $displayName!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        currentScreen = Screen.Home(userName = displayName)
                                    },
                                    onCreateAccount = { currentScreen = Screen.SignUp },
                                    onRegisterTechnician = { currentScreen = Screen.TechnicianRegistration },
                                    onBack = { currentScreen = Screen.Welcome }
                                )
                            }
                            is Screen.SignUp -> {
                                SignUpScreen(
                                    onSignUpSuccess = { fullName ->
                                        Toast.makeText(
                                            this@MainActivity,
                                            "Account created successfully for $fullName!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        currentScreen = Screen.Home(userName = fullName)
                                    },
                                    onNavigateToLogin = { currentScreen = Screen.Login },
                                    onBack = { currentScreen = Screen.Welcome }
                                )
                            }
                            is Screen.TechnicianRegistration -> {
                                TechnicianRegistrationScreen(
                                    onRegistrationSuccess = { tech ->
                                        currentScreen = Screen.Home(userName = tech.name)
                                    },
                                    onBack = { currentScreen = Screen.Welcome }
                                )
                            }
                            is Screen.Home -> {
                                HomeScreen(
                                    userName = screen.userName,
                                    onLogout = {
                                        Toast.makeText(
                                            this@MainActivity,
                                            "Logged out successfully",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        currentScreen = Screen.Welcome
                                    },
                                    onRequestMaintenanceClick = {
                                        currentScreen = Screen.RequestMaintenance(userName = screen.userName)
                                    },
                                    onRepairDetailClick = { req ->
                                        currentScreen = Screen.RepairDetail(request = req, userName = screen.userName)
                                    },
                                    onRegisterTechnicianClick = {
                                        currentScreen = Screen.TechnicianRegistration
                                    },
                                    onServiceSelected = { service ->
                                        Toast.makeText(
                                            this@MainActivity,
                                            "Selected $service! Service request recorded.",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                )
                            }
                            is Screen.RequestMaintenance -> {
                                RequestMaintenanceScreen(
                                    onBack = { currentScreen = Screen.Home(userName = screen.userName) },
                                    onRequestSubmitted = { newReq ->
                                        Toast.makeText(
                                            this@MainActivity,
                                            "Maintenance request submitted! ID: ${newReq.id}",
                                            Toast.LENGTH_LONG
                                        ).show()
                                        currentScreen = Screen.RepairDetail(request = newReq, userName = screen.userName)
                                    }
                                )
                            }
                            is Screen.RepairDetail -> {
                                RepairDetailScreen(
                                    request = screen.request,
                                    onBack = { currentScreen = Screen.Home(userName = screen.userName) },
                                    onCallTechnician = {
                                        Toast.makeText(
                                            this@MainActivity,
                                            "Contacting technician ${screen.request.technicianName}...",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    private fun String.capitalizeFirstLetter(): String {
        return this.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
    }
}
