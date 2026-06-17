package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.*
import com.example.ui.PadayalViewModel
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun AdminDashboardCoordinator(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    // Determine active admin sub-tab
    var adminTab by remember { mutableStateOf("Analytics") }
    val adminTabs = listOf("Analytics", "Menu CRUD", "Bookings", "Enquiries", "Testimonials", "Articles")

    val contacts by viewModel.contacts.collectAsState()
    val reservations by viewModel.reservations.collectAsState()
    val menuItems by viewModel.menuItems.collectAsState()
    val allReviews by viewModel.allReviews.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        // horizontal selection scroll bar
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(adminTabs) { tab ->
                val isSelected = adminTab == tab
                
                // Add notifications badge count logic dynamically
                val badgeCount = when (tab) {
                    "Bookings" -> reservations.count { it.status == "PENDING" }
                    "Enquiries" -> contacts.size
                    "Testimonials" -> allReviews.count { !it.isApproved }
                    else -> 0
                }

                Box(modifier = Modifier.testTag("admin_tab_chip_${tab.lowercase().replace(" ", "_")}")) {
                    FilterChip(
                        selected = isSelected,
                        onClick = { adminTab = tab },
                        label = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(tab)
                                if (badgeCount > 0) {
                                    Box(
                                        modifier = Modifier
                                            .size(18.dp)
                                            .background(ErrorRed, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "$badgeCount",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White
                                            )
                                        )
                                    }
                                }
                            }
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ForestGreen,
                            selectedLabelColor = Cream,
                            containerColor = SoftCream,
                            labelColor = EarthBrown
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = SoftSage
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Render sections dynamically
        Box(modifier = Modifier.weight(1f)) {
            when (adminTab) {
                "Analytics" -> AdminAnalyticsTab(viewModel)
                "Menu CRUD" -> AdminMenuCrudTab(viewModel)
                "Bookings" -> AdminBookingsTab(viewModel)
                "Enquiries" -> AdminEnquiriesTab(viewModel)
                "Testimonials" -> AdminReviewsTab(viewModel)
                "Articles" -> AdminArticlesTab(viewModel)
            }
        }
    }
}

@Composable
fun AdminAnalyticsTab(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    val menuItems by viewModel.menuItems.collectAsState()
    val reservations by viewModel.reservations.collectAsState()
    val contacts by viewModel.contacts.collectAsState()
    val allReviews by viewModel.allReviews.collectAsState()

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Quick Stat Deck
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SoftCream)
                        .border(1.dp, SoftSage, RoundedCornerShape(16.dp))
                        .padding(12.dp)
                ) {
                    Column {
                        Icon(Icons.Default.RestaurantMenu, contentDescription = null, tint = ForestGreen)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Active Dishes", fontSize = 11.sp, color = EarthBrown.copy(alpha = 0.6f))
                        Text("${menuItems.size}", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold, color = EarthBrown))
                    }
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SoftCream)
                        .border(1.dp, SoftSage, RoundedCornerShape(16.dp))
                        .padding(12.dp)
                ) {
                    Column {
                        Icon(Icons.Default.Event, contentDescription = null, tint = WarmGold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Total Bookings", fontSize = 11.sp, color = EarthBrown.copy(alpha = 0.6f))
                        Text("${reservations.size}", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold, color = EarthBrown))
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SoftCream)
                        .border(1.dp, SoftSage, RoundedCornerShape(16.dp))
                        .padding(12.dp)
                ) {
                    Column {
                        Icon(Icons.Default.ContactMail, contentDescription = null, tint = Color(0xFF4FC3F7))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Customer Inquiries", fontSize = 11.sp, color = EarthBrown.copy(alpha = 0.6f))
                        Text("${contacts.size}", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold, color = EarthBrown))
                    }
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SoftCream)
                        .border(1.dp, SoftSage, RoundedCornerShape(16.dp))
                        .padding(12.dp)
                ) {
                    Column {
                        Icon(Icons.Default.RateReview, contentDescription = null, tint = Color(0xFFF06292))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Reviews (Score)", fontSize = 11.sp, color = EarthBrown.copy(alpha = 0.6f))
                        val avg = if (allReviews.isNotEmpty()) allReviews.map { it.rating }.average() else 5.0
                        Text("${String.format("%.1f", avg)} \u2605", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold, color = EarthBrown))
                    }
                }
            }
        }

        // Live Canvas Chart Drawing
        PremiumCard {
            Text(
                text = "DISHE CATEGORIES WEIGHT",
                style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.sp, fontWeight = FontWeight.Bold, color = LeafAccent)
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Compute counts
            val starters = menuItems.count { it.category == "Starters" }
            val mains = menuItems.count { it.category == "Main Course" }
            val desserts = menuItems.count { it.category == "Desserts" }
            val drinks = menuItems.count { it.category == "Beverages" }
            val maxCount = maxOf(1, starters, mains, desserts, drinks)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                val categoriesData = listOf(
                    Triple("Starters", starters, Color(0xFF81C784)),
                    Triple("Mains", mains, Color(0xFFA1887F)),
                    Triple("Desserts", desserts, Color(0xFFF06292)),
                    Triple("Drinks", drinks, Color(0xFF4FC3F7))
                )
                categoriesData.forEach { (name, count, color) ->
                    val pct = count.toFloat() / maxCount.toFloat()
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("$count", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = EarthBrown)
                        Box(
                            modifier = Modifier
                                .width(36.dp)
                                .height((100 * pct).dp)
                                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                .background(color)
                        )
                        Text(name, fontSize = 10.sp, color = EarthBrown, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Reservation Status Canvas Ratio Circle
        PremiumCard {
            Text(
                text = "RESERVATIION METRICS RATIO",
                style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.sp, fontWeight = FontWeight.Bold, color = LeafAccent)
            )
            Spacer(modifier = Modifier.height(12.dp))

            val pending = reservations.count { it.status == "PENDING" }
            val confirmed = reservations.count { it.status == "CONFIRMED" }
            val total = pending + confirmed

            if (total == 0) {
                Text(
                    "No booking trends registered to represent ratios.",
                    style = MaterialTheme.typography.bodySmall,
                    color = EarthBrown.copy(alpha = 0.5f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
                )
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Canvas(modifier = Modifier.size(100.dp)) {
                        val stroke = Stroke(width = 16.dp.toPx())
                        val pendingAngle = (pending.toFloat() / total.toFloat()) * 360f
                        val confirmedAngle = (confirmed.toFloat() / total.toFloat()) * 360f

                        // Draw pending (Gold)
                        drawArc(
                            color = WarmGold,
                            startAngle = 0f,
                            sweepAngle = pendingAngle,
                            useCenter = false,
                            style = stroke
                        )
                        // Draw confirmed (Green)
                        drawArc(
                            color = ForestGreen,
                            startAngle = pendingAngle,
                            sweepAngle = confirmedAngle,
                            useCenter = false,
                            style = stroke
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(modifier = Modifier.size(12.dp).background(WarmGold, CircleShape))
                            Text("Pending: $pending (${String.format("%.0f", (pending.toFloat() / total) * 100)}%)", fontSize = 12.sp, color = EarthBrown)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Box(modifier = Modifier.size(12.dp).background(ForestGreen, CircleShape))
                            Text("Confirmed: $confirmed (${String.format("%.0f", (confirmed.toFloat() / total) * 100)}%)", fontSize = 12.sp, color = EarthBrown)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminMenuCrudTab(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    val items by viewModel.menuItems.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var selectedItemForEdit by remember { mutableStateOf<MenuItem?>(null) }

    Box(modifier = modifier.fillMaxSize()) {
        if (items.isEmpty()) {
            EmptyPlaceholder(
                icon = Icons.Default.NoFood,
                title = "Menu Database is Empty",
                description = "Add native organic dishes using the button below."
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(items) { dish ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(SoftCream)
                            .border(1.dp, SoftSage, RoundedCornerShape(12.dp))
                            .padding(12.dp)
                    ) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(dish.name, fontWeight = FontWeight.Bold, color = EarthBrown, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text("${dish.category} • ₹${dish.price}", fontSize = 12.sp, color = LeafAccent, fontWeight = FontWeight.Bold)
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                IconButton(
                                    onClick = {
                                        selectedItemForEdit = dish
                                        showDialog = true
                                    },
                                    modifier = Modifier.testTag("edit_dish_button_${dish.id}")
                                ) {
                                    Icon(Icons.Default.Edit, contentDescription = "Edit recipe details", tint = ForestGreen)
                                }
                                IconButton(
                                    onClick = { viewModel.deleteMenuItem(dish.id) },
                                    modifier = Modifier.testTag("delete_dish_button_${dish.id}")
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = "Delete from menu database", tint = ErrorRed)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Floating Action Button to Add Menu
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            FloatingActionButton(
                onClick = {
                    selectedItemForEdit = null
                    showDialog = true
                },
                containerColor = ForestGreen,
                contentColor = Cream,
                modifier = Modifier.testTag("add_dish_fab")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Enter new dish parameters")
            }
        }
    }

    // Dynamic Edit/Create Dialog Sheet
    if (showDialog) {
        var name by remember { mutableStateOf(selectedItemForEdit?.name ?: "") }
        var category by remember { mutableStateOf(selectedItemForEdit?.category ?: "Starters") }
        var description by remember { mutableStateOf(selectedItemForEdit?.description ?: "") }
        var price by remember { mutableStateOf(selectedItemForEdit?.price?.toString() ?: "7.0") }
        var prepTime by remember { mutableStateOf(selectedItemForEdit?.preparationTime ?: "10 mins") }
        var available by remember { mutableStateOf(selectedItemForEdit?.isAvailable ?: true) }

        val cats = listOf("Starters", "Main Course", "Desserts", "Beverages")

        Dialog(onDismissRequest = { showDialog = false }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Cream)
                    .border(2.dp, ForestGreen, RoundedCornerShape(24.dp))
                    .padding(20.dp)
            ) {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (selectedItemForEdit == null) "Add Menu Dish" else "Edit Menu Dish",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = EarthBrown)
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Dish Name") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen),
                        modifier = Modifier.fillMaxWidth().testTag("dish_form_name_input")
                    )

                    // Category selection dropdown tags
                    Text("Select Category:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = EarthBrown)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        cats.forEach { cat ->
                            val active = category == cat
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (active) ForestGreen else SoftSage)
                                    .clickable { category = cat }
                                    .padding(horizontal = 6.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = if (cat == "Main Course") "Main" else cat,
                                    color = if (active) Cream else EarthBrown,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Ingredients Story Description") },
                        minLines = 2,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen),
                        modifier = Modifier.fillMaxWidth().testTag("dish_form_description_input")
                    )

                    OutlinedTextField(
                        value = price,
                        onValueChange = { price = it },
                        label = { Text("Price Unit (₹)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen),
                        modifier = Modifier.fillMaxWidth().testTag("dish_form_price_input")
                    )

                    OutlinedTextField(
                        value = prepTime,
                        onValueChange = { prepTime = it },
                        label = { Text("Preparation Time estimation") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = available,
                            onCheckedChange = { available = it },
                            colors = CheckboxDefaults.colors(checkedColor = ForestGreen)
                        )
                        Text("Available Status in Store", color = EarthBrown)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TextButton(
                            onClick = { showDialog = false },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Discard", color = ErrorRed)
                        }

                        Button(
                            onClick = {
                                val prVal = price.toDoubleOrNull() ?: 5.0
                                if (selectedItemForEdit == null) {
                                    viewModel.addMenuItem(name, category, description, prVal, prepTime, available)
                                } else {
                                    val updated = selectedItemForEdit!!.copy(
                                        name = name,
                                        category = category,
                                        description = description,
                                        price = prVal,
                                        preparationTime = prepTime,
                                        isAvailable = available
                                    )
                                    viewModel.updateMenuItem(updated)
                                }
                                showDialog = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen, contentColor = Cream),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f).testTag("dish_form_save_button")
                        ) {
                            Text("Save Entry", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminBookingsTab(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    val reservations by viewModel.reservations.collectAsState()

    if (reservations.isEmpty()) {
        EmptyPlaceholder(
            icon = Icons.Default.Event,
            title = "No Bookings Logged",
            description = "Customer reservation slips will populate here dynamically."
        )
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(reservations) { booking ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SoftCream)
                        .border(1.dp, SoftSage, RoundedCornerShape(16.dp))
                        .padding(16.dp)
                ) {
                    Column {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                            Column {
                                Text(booking.customerName, fontWeight = FontWeight.Bold, color = EarthBrown)
                                Text(booking.customerEmail, fontSize = 11.sp, color = EarthBrown.copy(alpha = 0.5f))
                            }
                            StatusBadge(status = booking.status)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Divider(color = SoftSage, thickness = 0.5.dp)
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Date/Time: ${booking.date} @ ${booking.time}", fontSize = 12.sp, color = EarthBrown, fontWeight = FontWeight.Bold)
                            Text("Cap: ${booking.guestCount} Plazas", fontSize = 12.sp, color = EarthBrown, fontWeight = FontWeight.Bold)
                        }
                        if (booking.specialNotes.isNotEmpty()) {
                            Text("Guest Request: \"${booking.specialNotes}\"", fontSize = 11.sp, color = EarthBrown.copy(alpha = 0.7f), modifier = Modifier.padding(top = 4.dp))
                        }

                        // Status Adjustment buttons
                        if (booking.status == "PENDING") {
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Button(
                                    onClick = { viewModel.updateReservationStatus(booking.id, booking, "CANCELLED") },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFCDD2), contentColor = Color(0xFFB71C1C)),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.weight(1f).height(36.dp).testTag("cancel_booking_button_${booking.id}"),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Text("Refuse/Cancel", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                                Button(
                                    onClick = { viewModel.updateReservationStatus(booking.id, booking, "CONFIRMED") },
                                    colors = ButtonDefaults.buttonColors(containerColor = SoftSage, contentColor = DeepSage),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.weight(1f).height(36.dp).testTag("confirm_booking_button_${booking.id}"),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Text("CONFIRM BOOKING", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        } else {
                            // Option to delete cleared record
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                                TextButton(
                                    onClick = { viewModel.deleteReservation(booking.id) },
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp), tint = ErrorRed)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Remove Record", color = ErrorRed, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminEnquiriesTab(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    val contacts by viewModel.contacts.collectAsState()

    if (contacts.isEmpty()) {
        EmptyPlaceholder(
            icon = Icons.Default.Inbox,
            title = "Enquiry Inbox Clean",
            description = "Guest forms submissions will list here."
        )
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(contacts) { inquiry ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SoftCream)
                        .border(1.dp, SoftSage, RoundedCornerShape(12.dp))
                        .padding(16.dp)
                ) {
                    Column {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top, modifier = Modifier.fillMaxWidth()) {
                            Column {
                                Text(inquiry.name, fontWeight = FontWeight.Bold, color = EarthBrown)
                                Text(inquiry.email, fontSize = 11.sp, color = EarthBrown.copy(alpha = 0.5f))
                            }
                            IconButton(onClick = { viewModel.deleteContact(inquiry.id) }) {
                                Icon(Icons.Default.Check, contentDescription = "Resolve customer enquiry", tint = ForestGreen)
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = inquiry.message,
                            style = MaterialTheme.typography.bodySmall.copy(color = EarthBrown, lineHeight = 16.sp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AdminReviewsTab(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    val reviews by viewModel.allReviews.collectAsState()

    if (reviews.isEmpty()) {
        EmptyPlaceholder(
            icon = Icons.Default.RateReview,
            title = "No Feedback Found",
            description = "Write some reviews in customer tab to populate logs."
        )
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(reviews) { review ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SoftCream)
                        .border(1.dp, SoftSage, RoundedCornerShape(16.dp))
                        .padding(16.dp)
                ) {
                    Column {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                            Text(review.customerName, fontWeight = FontWeight.Bold, color = EarthBrown)
                            RatingStars(rating = review.rating, size = 12f)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "\"${review.feedback}\"",
                            style = MaterialTheme.typography.bodySmall.copy(color = EarthBrown, lineHeight = 16.sp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (review.isApproved) SoftSage else Color(0xFFFFE0B2))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = if (review.isApproved) "LIVE ON HOME" else "PENDING APPROVAL",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (review.isApproved) DeepSage else Color(0xFFE65100)
                                )
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                if (!review.isApproved) {
                                    Button(
                                        onClick = { viewModel.approveReview(review) },
                                        colors = ButtonDefaults.buttonColors(containerColor = ForestGreen, contentColor = Cream),
                                        contentPadding = PaddingValues(horizontal = 10.dp),
                                        modifier = Modifier.height(28.dp).testTag("approve_review_button_${review.id}")
                                    ) {
                                        Text("Approve Testimony", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                                IconButton(
                                    onClick = { viewModel.deleteReview(review.id) },
                                    modifier = Modifier.size(28.dp)
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = null, tint = ErrorRed, modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminArticlesTab(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    val articles by viewModel.articles.collectAsState()

    var showForm by remember { mutableStateOf(false) }

    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Philosophy") }
    var content by remember { mutableStateOf("") }

    val categories = listOf("Philosophy", "Ingredients", "Healthy Tips")

    if (showForm) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            PremiumCard {
                Text("Draft Wellness Hub Article", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = EarthBrown))
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Article Title") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text("Article Topic Category:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = EarthBrown)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    categories.forEach { cat ->
                        val act = category == cat
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (act) ForestGreen else SoftSage)
                                .clickable { category = cat }
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                        ) {
                            Text(cat, color = if (act) Cream else EarthBrown, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    label = { Text("Article Wisdom Body Content") },
                    minLines = 4,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    TextButton(onClick = { showForm = false }, modifier = Modifier.weight(1f)) {
                        Text("Discard Draft", color = ErrorRed)
                    }
                    Button(
                        onClick = {
                            viewModel.addArticle(title, category, content)
                            title = ""
                            content = ""
                            showForm = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = ForestGreen, contentColor = Cream),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Publish Post", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    } else {
        Box(modifier = modifier.fillMaxSize()) {
            if (articles.isEmpty()) {
                EmptyPlaceholder(
                    icon = Icons.Default.Book,
                    title = "No Articles",
                    description = "Write blog articles dynamically using the button below."
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(articles) { post ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(SoftCream)
                                .border(1.dp, SoftSage, RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Row(horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(post.title, fontWeight = FontWeight.Bold, color = EarthBrown, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(post.category.uppercase(), fontSize = 11.sp, color = LeafAccent, fontWeight = FontWeight.Bold)
                                }
                                IconButton(onClick = { viewModel.deleteArticle(post.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Remove article", tint = ErrorRed)
                                }
                            }
                        }
                    }
                }
            }

            Box(modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)) {
                FloatingActionButton(
                    onClick = { showForm = true },
                    containerColor = ForestGreen,
                    contentColor = Cream
                ) {
                    Icon(Icons.Default.Create, contentDescription = "Write blog post")
                }
            }
        }
    }
}
