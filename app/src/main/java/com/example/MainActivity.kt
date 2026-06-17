package com.example

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.*
import com.example.ui.PadayalViewModel
import com.example.ui.screens.*
import com.example.ui.theme.*

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        val viewModel: PadayalViewModel = viewModel()
        val toastMessage by viewModel.toastMessage.collectAsState()
        val context = LocalContext.current

        // Dynamic native Toast delivery for responsive CRUD actions
        LaunchedEffect(toastMessage) {
          toastMessage?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
            viewModel.clearToast()
          }
        }

        Scaffold(
          modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
          MainLayoutOrchestrator(
            viewModel = viewModel,
            modifier = Modifier.padding(innerPadding)
          )
        }
      }
    }
  }
}

@Composable
fun MainLayoutOrchestrator(
  viewModel: PadayalViewModel,
  modifier: Modifier = Modifier
) {
  val currentUser by viewModel.currentUser.collectAsState()
  var currentTab by remember { mutableStateOf("Home") }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(Cream)
  ) {
    // Elegant Premium Branded Header
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
        .background(
          Brush.horizontalGradient(
            colors = listOf(DeepMaroon, Color(0xFF5E0013))
          )
        )
        .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Box(
            modifier = Modifier
              .size(38.dp)
              .background(Cream.copy(alpha = 0.2f), CircleShape),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.Eco,
              contentDescription = null,
              tint = Gold,
              modifier = Modifier.size(22.dp)
            )
          }
          Column {
            Text(
              text = "Leaf",
              style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.ExtraBold,
                color = Cream
              )
            )
            Text(
              text = "No Oil No Boil • Designed by Tharun",
              style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 9.sp,
                color = Gold,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.5.sp
              )
            )
          }
        }

        // Active Session Badge count or Quick Logout action
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          if (currentUser != null) {
            Column(horizontalAlignment = Alignment.End) {
              Text(
                text = currentUser!!.name,
                style = MaterialTheme.typography.bodySmall.copy(
                  fontWeight = FontWeight.Bold,
                  color = Cream
                )
              )
              Text(
                text = currentUser!!.role,
                style = MaterialTheme.typography.labelSmall.copy(
                  fontSize = 8.sp,
                  color = Gold,
                  fontWeight = FontWeight.ExtraBold
                )
              )
            }
            IconButton(
              onClick = { viewModel.logout() },
              modifier = Modifier.size(32.dp).testTag("logout_profile_btn")
            ) {
              Icon(
                imageVector = Icons.Default.ExitToApp,
                contentDescription = "Log out of current profile session",
                tint = Gold,
                modifier = Modifier.size(18.dp)
              )
            }
          } else {
            Box(
              modifier = Modifier
                .background(Gold, RoundedCornerShape(6.dp))
                .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
              Text(
                text = "SESSION OFFLINE",
                style = MaterialTheme.typography.labelSmall.copy(
                  fontSize = 8.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color.Black
                )
              )
            }
          }
        }
      }
    }

    // Active screen switcher block
    Box(
      modifier = Modifier
        .weight(1f)
        .fillMaxWidth()
    ) {
      when (currentTab) {
        "Home" -> CustomerHomeScreen(viewModel, onNavigateToMenu = { currentTab = "Menu" })
        "Menu" -> CustomerMenuScreen(viewModel)
        "Book Table" -> CustomerBookingsAndWellnessScreen(viewModel)
        "Orders & Map" -> {
            Box(modifier = Modifier.fillMaxSize()) {
                CustomerOrdersAndTrackingScreen(viewModel)
                
                val activeTrackingOrder by viewModel.activeTrackingOrder.collectAsState()
                var triggerFireworks by remember { mutableStateOf(false) }
                
                LaunchedEffect(activeTrackingOrder) {
                    if (activeTrackingOrder != null && activeTrackingOrder?.status == "CONFIRMED") {
                        triggerFireworks = true
                    }
                }
                
                if (triggerFireworks) {
                    CrackersBurstEffect(modifier = Modifier.fillMaxSize()) {
                        triggerFireworks = false
                    }
                }
            }
        }
        "My Profile" -> CustomerProfileScreen(viewModel)
        "Partner Desk" -> DeliveryPartnerScreen(viewModel)
        "Admin Dashboard" -> {
          // If logged-in user is not admin, force secure administrative login block
          if (currentUser == null || currentUser!!.role != "ADMIN") {
            AdminSessionGatekeeper(viewModel)
          } else {
            AdminDashboardCoordinator(viewModel)
          }
        }
      }
    }

    // Adaptive Bottom Navigation bar (highly responsive with scrolling columns if needed)
    NavigationBar(
      containerColor = SoftCream,
      contentColor = DeepMaroon,
      tonalElevation = 8.dp,
      modifier = Modifier.navigationBarsPadding().testTag("bottom_nav_bar")
    ) {
      val navItems = listOf(
        "Home" to Icons.Default.Home,
        "Menu" to Icons.Default.RestaurantMenu,
        "Book Table" to Icons.Default.Event,
        "Orders & Map" to Icons.Default.Map,
        "My Profile" to Icons.Default.Person,
        "Partner Desk" to Icons.Default.DirectionsCar,
        "Admin Dashboard" to Icons.Default.AdminPanelSettings
      )

      navItems.forEach { (name, icon) ->
        val active = currentTab == name
        NavigationBarItem(
          selected = active,
          onClick = { currentTab = name },
          label = { Text(name, fontSize = 8.sp, fontWeight = FontWeight.Bold, maxLines = 1) },
          icon = { Icon(imageVector = icon, contentDescription = "$name Screen", modifier = Modifier.size(20.dp)) },
          colors = NavigationBarItemDefaults.colors(
            selectedIconColor = DeepMaroon,
            selectedTextColor = DeepMaroon,
            unselectedIconColor = DarkText.copy(alpha = 0.4f),
            unselectedTextColor = DarkText.copy(alpha = 0.4f),
            indicatorColor = Gold.copy(alpha = 0.25f)
          ),
          modifier = Modifier.testTag("nav_item_${name.lowercase().replace(" ", "_")}")
        )
      }
    }
  }
}

@Composable
fun AdminSessionGatekeeper(
  viewModel: PadayalViewModel,
  modifier: Modifier = Modifier
) {
  var emailInput by remember { mutableStateOf("") }
  var isRegistering by remember { mutableStateOf(false) }

  var regName by remember { mutableStateOf("") }
  var regPhone by remember { mutableStateOf("") }

  Box(
    modifier = modifier
      .fillMaxSize()
      .padding(20.dp),
    contentAlignment = Alignment.Center
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(24.dp))
        .background(SoftCream)
        .border(1.dp, SoftSage, RoundedCornerShape(24.dp))
        .padding(24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      Icon(
        imageVector = Icons.Default.Lock,
        contentDescription = null,
        tint = ForestGreen,
        modifier = Modifier.size(56.dp)
      )

      Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
          text = if (isRegistering) "Register Leaf Seat" else "Secure Administrative Login",
          style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.Bold,
            color = EarthBrown
          )
        )
        Text(
          text = if (isRegistering) "Create your healthy account to get going" else "Authenticate using admin credentials to unlock analytics.",
          style = MaterialTheme.typography.bodySmall.copy(
            color = EarthBrown.copy(alpha = 0.6f)
          ),
          textAlign = TextAlign.Center
        )
      }

      OutlinedTextField(
        value = emailInput,
        onValueChange = { emailInput = it },
        label = { Text("E-mail Address") },
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
          focusedBorderColor = ForestGreen,
          unfocusedBorderColor = SoftSage
        ),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("admin_login_email_input")
      )

      if (isRegistering) {
        OutlinedTextField(
          value = regName,
          onValueChange = { regName = it },
          label = { Text("Visitor Name") },
          singleLine = true,
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = ForestGreen,
            unfocusedBorderColor = SoftSage
          ),
          modifier = Modifier.fillMaxWidth().testTag("reg_name_input")
        )
        OutlinedTextField(
          value = regPhone,
          onValueChange = { regPhone = it },
          label = { Text("WhatsApp Contact number") },
          singleLine = true,
          colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = ForestGreen,
            unfocusedBorderColor = SoftSage
          ),
          modifier = Modifier.fillMaxWidth()
        )
      }

      // Quick access buttons
      Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
      ) {
        TextButton(
          onClick = { isRegistering = !isRegistering }
        ) {
          Text(if (isRegistering) "Sign In instead" else "Register a Guest", color = ForestGreen, fontWeight = FontWeight.Bold)
        }
      }

      Button(
        onClick = {
          if (isRegistering) {
            viewModel.signUp(emailInput, regName, regPhone)
          } else {
            viewModel.login(emailInput) { /* handled by VM toast */ }
          }
        },
        colors = ButtonDefaults.buttonColors(containerColor = ForestGreen, contentColor = Cream),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
          .fillMaxWidth()
          .height(44.dp)
          .testTag("admin_login_submit_button")
      ) {
        Text(if (isRegistering) "REGISTER ACCOUNT" else "CONTINUE ACCESS", fontWeight = FontWeight.Bold)
      }

      // Quick-test dashboard presets to assist reviews
      Spacer(modifier = Modifier.height(4.dp))
      Divider(color = SoftSage, thickness = 0.5.dp)
      Spacer(modifier = Modifier.height(4.dp))
      Text("QUICK-TEST REVIEWS CLINICAL PRESETS:", fontSize = 10.sp, color = EarthBrown.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)

      Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Button(
          onClick = {
            viewModel.login("admin@padayal.com") { /* ok */ }
          },
          colors = ButtonDefaults.buttonColors(containerColor = WarmGold, contentColor = Color.Black),
          shape = RoundedCornerShape(8.dp),
          contentPadding = PaddingValues(horizontal = 4.dp),
          modifier = Modifier
            .weight(1f)
            .height(34.dp)
            .testTag("demo_login_admin_button")
        ) {
          Text("LOG IN AS ADMIN", fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }

        Button(
          onClick = {
            viewModel.login("guest@padayal.com") { /* ok */ }
          },
          colors = ButtonDefaults.buttonColors(containerColor = SoftSage, contentColor = DeepSage),
          shape = RoundedCornerShape(8.dp),
          contentPadding = PaddingValues(horizontal = 4.dp),
          modifier = Modifier
            .weight(1f)
            .height(34.dp)
            .testTag("demo_login_guest_button")
        ) {
          Text("LOG IN AS GUEST", fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
      }
    }
  }
}
