package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.ui.draw.scale
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.foundation.Canvas
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.PadayalViewModel
import com.example.ui.components.*
import com.example.ui.theme.*
import coil.compose.AsyncImage

@Composable
fun CustomerHomeScreen(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier,
    onNavigateToMenu: () -> Unit = {}
) {
    val approvedReviews by viewModel.approvedReviews.collectAsState()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp)
    ) {
        // Hero Section
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(ForestGreen, DeepSage)
                        )
                    )
                    .padding(24.dp)
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .background(WarmGold.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                            .border(1.dp, WarmGold, RoundedCornerShape(8.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "NO OIL • NO BOIL",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Cream
                            )
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Experience Alive Food for Cellular Magic",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = Cream,
                            lineHeight = 32.sp
                        )
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Revive your health automatically. Every meal is prepared purely without heating or boiling, preserving active living plant enzymes and natural oils.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Cream.copy(alpha = 0.85f),
                            lineHeight = 22.sp
                        )
                    )
                }
            }
        }

        // Food Section Touch Entry CTA
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SoftSage.copy(alpha = 0.4f)),
                border = BorderStroke(1.5.dp, ForestGreen.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(20.dp),
                onClick = onNavigateToMenu,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_food_section_banner_card")
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(ForestGreen, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.RestaurantMenu,
                            contentDescription = "Food Section Leaf Menu",
                            tint = Cream,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "OFFICIAL FOOD SECTION",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = ForestGreen,
                                letterSpacing = 1.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Pure No-Oil Alive Feast",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = EarthBrown
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Browse, add molecular plant curries, enzyme boosters, and uncooked dishes directly to your plate.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = EarthBrown.copy(alpha = 0.8f),
                                lineHeight = 16.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "TOUCH TO EXPLORE FOODS",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = ForestGreen
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(imageVector = Icons.Default.ArrowForward, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(14.dp))
                        }
                    }
                }
            }
        }

        // Restaurant Story & Philosophy
        item {
            PremiumCard {
                PremiumSectionHeader(
                    title = "Pure Living Philosophy",
                    subtitle = "Our Noble Genesis"
                )
                Text(
                    text = "Padayal was founded under the profound realization that everything your body needs is created complete by the sun and earth. Standard heating above 118°F completely denatures nutrients and deactivates crucial digestive enzymes.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = EarthBrown,
                        lineHeight = 22.sp
                    )
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(SoftSage, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Spa,
                            contentDescription = null,
                            tint = ForestGreen
                        )
                    }
                    Column {
                        Text(
                            text = "100% Uncooked Organic",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = EarthBrown
                            )
                        )
                        Text(
                            text = "Direct cosmic Prana nutrition in every bite.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = EarthBrown.copy(alpha = 0.7f)
                            )
                        )
                    }
                }
            }
        }

        // Health Benefits Grid
        item {
            PremiumCard {
                PremiumSectionHeader(
                    title = "Therapeutic Rewards",
                    subtitle = "Health benefits"
                )
                val benefits = listOf(
                    Icons.Default.Favorite to "Heart Vitality" to "Elastic blood vessels protected by natural raw fats of coconut milk instead of trans-fats.",
                    Icons.Default.FilterAlt to "Kidney Care" to "High-fiber banana stem items act as deep filters, naturally dissolving oxalates.",
                    Icons.Default.Bolt to "Instant Energy" to "Raw enzymes digest within 30 minutes, preventing blood slumps or heaviness.",
                    Icons.Default.Shield to "Diabetes Reversal" to "Slow release raw carbs promote steady insulin metrics without spikes."
                )

                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    benefits.forEach { (pair, desc) ->
                        val (icon, name) = pair
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(SoftSage, RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = name,
                                    tint = ForestGreen,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = name,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = EarthBrown
                                    )
                                )
                                Text(
                                    text = desc,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = EarthBrown.copy(alpha = 0.7f),
                                        lineHeight = 16.sp
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }

        // Testimonials Row
        item {
            Text(
                text = "HEALED GUEST STORIES",
                style = MaterialTheme.typography.labelMedium.copy(
                    letterSpacing = 2.sp,
                    fontWeight = FontWeight.Bold,
                    color = LeafAccent
                ),
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "What Our Visitors Say",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = EarthBrown
                ),
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            if (approvedReviews.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Ready to hear from you. Add a review!", color = EarthBrown.copy(alpha = 0.5f))
                }
            } else {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    items(approvedReviews) { review ->
                        Box(
                            modifier = Modifier
                                .width(280.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(SoftCream)
                                .border(1.dp, SoftSage, RoundedCornerShape(16.dp))
                                .padding(16.dp)
                        ) {
                            Column {
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = review.customerName,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = EarthBrown
                                        ),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f)
                                    )
                                    RatingStars(rating = review.rating, size = 14f)
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "\"${review.feedback}\"",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = EarthBrown.copy(alpha = 0.8f),
                                        lineHeight = 18.sp
                                    ),
                                    maxLines = 4,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // Nobel Designer Branding Signature (Designed by Tharun)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Eco,
                            contentDescription = null,
                            tint = Gold,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "Designed & Crafted by Tharun",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = EarthBrown.copy(alpha = 0.5f),
                                letterSpacing = 1.sp
                            )
                        )
                    }
                    Text(
                        text = "Core Organic Wellness • Edition 2026",
                        fontSize = 10.sp,
                        color = EarthBrown.copy(alpha = 0.4f),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun CustomerMenuScreen(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    val filteredItems by viewModel.filteredMenuItems.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val priceSort by viewModel.selectedPriceSort.collectAsState()
    val ratingFilter by viewModel.selectedRatingFilter.collectAsState()
    val wishlistIds by viewModel.wishlistIds.collectAsState()
    val cartItems by viewModel.cartItems.collectAsState()

    val categories = listOf("All", "Starters", "Main Course", "Desserts", "Beverages")

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        // Search & Filter
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = searchQuery,
            onValueChange = { viewModel.updateQuery(it) },
            placeholder = { Text("Search molecular raw dishes, juices...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = DeepMaroon) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { viewModel.updateQuery("") }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear search", tint = DeepMaroon)
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(24.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = SoftCream,
                unfocusedContainerColor = SoftCream,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("search_bar_input")
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Horizontal Category Tabs
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                val isSelected = selectedCategory == category
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.updateCategory(category) },
                    label = { Text(category, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = DeepMaroon,
                        selectedLabelColor = Cream,
                        containerColor = SoftCream,
                        labelColor = DarkText
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = isSelected,
                        borderColor = Color.LightGray.copy(alpha = 0.5f),
                        selectedBorderColor = DeepMaroon
                    ),
                    modifier = Modifier.testTag("category_chip_${category.lowercase().replace(" ", "_")}")
                )
            }
        }

        // Horizontal Extra Filters Row (Sort prices and levels)
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Price sorting chip
            val priceLabel = when (priceSort) {
                "LOW_TO_HIGH" -> "Price: Low to High"
                "HIGH_TO_LOW" -> "Price: High to Low"
                else -> "Sort by Price"
            }
            FilterChip(
                selected = priceSort != "NONE",
                onClick = {
                    val next = when (priceSort) {
                        "LOW_TO_HIGH" -> "HIGH_TO_LOW"
                        "HIGH_TO_LOW" -> "NONE"
                        else -> "LOW_TO_HIGH"
                    }
                    viewModel.updatePriceSort(next)
                },
                label = { Text(priceLabel, fontSize = 10.sp) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Gold.copy(alpha = 0.25f),
                    selectedLabelColor = DeepMaroon,
                    containerColor = SoftCream,
                    labelColor = DarkText
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = priceSort != "NONE",
                    borderColor = Color.Transparent,
                    selectedBorderColor = Gold
                )
            )

            // Rating Filter chip (Toggle >= 4 Rating)
            val holdsRating = ratingFilter >= 4
            FilterChip(
                selected = holdsRating,
                onClick = {
                    val next = if (holdsRating) 0 else 4
                    viewModel.updateRatingFilter(next)
                },
                label = { Text("Top Rated (★ 4.0+)", fontSize = 10.sp) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Gold.copy(alpha = 0.25f),
                    selectedLabelColor = DeepMaroon,
                    containerColor = SoftCream,
                    labelColor = DarkText
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = holdsRating,
                    borderColor = Color.Transparent,
                    selectedBorderColor = Gold
                )
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Dishes List
        if (filteredItems.isEmpty()) {
            EmptyPlaceholder(
                icon = Icons.Default.NoFood,
                title = "No Delicacies Match Selection",
                description = "Relax search parameters or try ingredients like 'raw energy', 'coconut', or 'sweet leaf juice'."
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(filteredItems) { dish ->
                    // Determine how many are currently in our shopping cart
                    val cartQty = cartItems[dish] ?: 0

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(SoftCream)
                            .border(1.dp, Gold.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                            .padding(14.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            // Circular icon representing the dish category
                            val iconColor = when (dish.category) {
                                "Starters" -> Color(0xFFE0A96D)
                                "Main Course" -> DeepMaroon
                                "Desserts" -> Color(0xFFD85A7F)
                                "Beverages" -> Color(0xFF5390D9)
                                else -> DeepMaroon
                            }
                            val iconVector = when (dish.category) {
                                "Starters" -> Icons.Default.Yard
                                "Main Course" -> Icons.Default.RiceBowl
                                "Desserts" -> Icons.Default.Icecream
                                "Beverages" -> Icons.Default.LocalCafe
                                else -> Icons.Default.Eco
                            }

                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(iconColor.copy(alpha = 0.1f))
                                    .border(1.dp, iconColor.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                if (dish.imageUrl.startsWith("http")) {
                                    AsyncImage(
                                        model = dish.imageUrl,
                                        contentDescription = dish.name,
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = androidx.compose.ui.layout.ContentScale.Crop
                                    )
                                } else {
                                    Icon(
                                        imageVector = iconVector,
                                        contentDescription = dish.category,
                                        tint = iconColor,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            // Plant symbol represents pure raw vegan No-Oil No-Boil style
                                            Icon(
                                                imageVector = Icons.Default.Eco,
                                                contentDescription = "Pure Raw Vegan",
                                                tint = ForestGreen,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Text(
                                                text = dish.name,
                                                style = MaterialTheme.typography.bodyMedium.copy(
                                                    fontWeight = FontWeight.Bold,
                                                    color = DarkText
                                                )
                                            )
                                        }

                                        // Rating indicator
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(2.dp),
                                            modifier = Modifier.padding(top = 2.dp)
                                        ) {
                                            val simulatedRatingValue = 4.0 + (dish.id % 11) * 0.1
                                            Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Gold, modifier = Modifier.size(12.dp))
                                            Text(
                                                text = "${String.format(java.util.Locale.US, "%.1f", simulatedRatingValue)} (Organic Feast)",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = DarkText.copy(alpha = 0.6f)
                                            )
                                        }
                                    }

                                    // Price indicator
                                    Text(
                                        text = "₹${String.format(java.util.Locale.US, "%.2f", dish.price)}",
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontWeight = FontWeight.ExtraBold,
                                            color = DeepMaroon
                                        ),
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = dish.description,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = DarkText.copy(alpha = 0.7f),
                                        lineHeight = 16.sp
                                    )
                                )

                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.AccessTime,
                                            contentDescription = null,
                                            tint = DarkText.copy(alpha = 0.4f),
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Text(
                                            text = dish.preparationTime,
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                color = DarkText.copy(alpha = 0.4f),
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                    }

                                    // Action bar: Favorites Wishlist & Add to Cart Counter
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        // Wishlist heart button
                                        val isWishlisted = wishlistIds.contains(dish.id)
                                        IconButton(
                                            onClick = { viewModel.toggleWishlist(dish.id) },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                imageVector = if (isWishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                                contentDescription = "Toggle wishlist",
                                                tint = if (isWishlisted) Color.Red else DarkText.copy(alpha = 0.4f),
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }

                                        // Morphic ADD button
                                        if (cartQty <= 0) {
                                            Button(
                                                onClick = { viewModel.addToCart(dish) },
                                                colors = ButtonDefaults.buttonColors(containerColor = DeepMaroon, contentColor = Cream),
                                                shape = RoundedCornerShape(12.dp),
                                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                                                modifier = Modifier.height(32.dp).testTag("add_item_${dish.id}")
                                            ) {
                                                Text("ADD", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                            }
                                        } else {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(DeepMaroon)
                                                    .padding(horizontal = 4.dp, vertical = 2.dp)
                                            ) {
                                                IconButton(
                                                    onClick = { viewModel.removeFromCart(dish) },
                                                    modifier = Modifier.size(24.dp)
                                                ) {
                                                    Icon(imageVector = Icons.Default.Remove, contentDescription = "Minus", tint = Cream, modifier = Modifier.size(12.dp))
                                                }
                                                Text(
                                                    text = "$cartQty",
                                                    color = Cream,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                IconButton(
                                                    onClick = { viewModel.addToCart(dish) },
                                                    modifier = Modifier.size(24.dp)
                                                ) {
                                                    Icon(imageVector = Icons.Default.Add, contentDescription = "Plus", tint = Cream, modifier = Modifier.size(12.dp))
                                                }
                                            }
                                        }
                                    }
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
fun CustomerBookingsAndWellnessScreen(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    var screenTab by remember { mutableStateOf(0) } // 0: Booking Form, 1: Wellness Hub
    val articles by viewModel.articles.collectAsState()
    val userReservations by viewModel.userReservations.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        // Screen toggle buttons
        TabRow(
            selectedTabIndex = screenTab,
            containerColor = Color.Transparent,
            contentColor = ForestGreen,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[screenTab]),
                    color = ForestGreen
                )
            },
            divider = {}
        ) {
            Tab(
                selected = screenTab == 0,
                onClick = { screenTab = 0 },
                text = { Text("Book a Table", fontWeight = FontWeight.Bold) },
                icon = { Icon(Icons.Default.Event, contentDescription = null) }
            )
            Tab(
                selected = screenTab == 1,
                onClick = { screenTab = 1 },
                text = { Text("Wellness Hub", fontWeight = FontWeight.Bold) },
                icon = { Icon(Icons.Default.LocalLibrary, contentDescription = null) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (screenTab == 0) {
            // BOOKING SCREEN
            var bookDate by remember { mutableStateOf("2026-06-20") }
            var bookTime by remember { mutableStateOf("13:00") }
            var guestCount by remember { mutableStateOf(2) }
            var specialNotes by remember { mutableStateOf("") }

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                item {
                    GradientBanner(
                        title = "Reserve Your Sacred Table",
                        description = "Please confirm your visit details. No-oil organic food takes minutes of gentle hand preparation. Ensure your place at our healthy hearth."
                    )
                }

                item {
                    PremiumCard {
                        Text(
                            text = "New Reservation Detail",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = EarthBrown
                            )
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        // Date field
                        OutlinedTextField(
                            value = bookDate,
                            onValueChange = { bookDate = it },
                            label = { Text("Desired Date (YYYY-MM-DD)") },
                            leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null) },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = ForestGreen,
                                unfocusedBorderColor = SoftSage
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("booking_date_input")
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        // Time field
                        OutlinedTextField(
                            value = bookTime,
                            onValueChange = { bookTime = it },
                            label = { Text("Desired Time (24h e.g., 12:30, 19:15)") },
                            leadingIcon = { Icon(Icons.Default.AccessTime, contentDescription = null) },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = ForestGreen,
                                unfocusedBorderColor = SoftSage
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("booking_time_input")
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        // Guest Count
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Guest Count: $guestCount",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = EarthBrown
                                )
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { if (guestCount > 1) guestCount-- },
                                    colors = ButtonDefaults.buttonColors(containerColor = SoftSage, contentColor = DeepSage),
                                    modifier = Modifier.size(36.dp),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Text("-", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                }
                                Button(
                                    onClick = { if (guestCount < 12) guestCount++ },
                                    colors = ButtonDefaults.buttonColors(containerColor = SoftSage, contentColor = DeepSage),
                                    modifier = Modifier.size(36.dp),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Text("+", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))

                        // Special instructions
                        OutlinedTextField(
                            value = specialNotes,
                            onValueChange = { specialNotes = it },
                            label = { Text("Special health needs or notes (Optional)") },
                            singleLine = false,
                            minLines = 2,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = ForestGreen,
                                unfocusedBorderColor = SoftSage
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        // Book action button
                        Button(
                            onClick = {
                                viewModel.bookTable(bookDate, bookTime, guestCount, specialNotes)
                                specialNotes = ""
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen, contentColor = Cream),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("book_table_submit_button")
                        ) {
                            Icon(Icons.Default.Check, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Submit Reservation Request", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Show personal reservations
                item {
                    Text(
                        text = "REGISTERED RESERVATIONS",
                        style = MaterialTheme.typography.labelSmall.copy(
                            letterSpacing = 2.sp,
                            fontWeight = FontWeight.Bold,
                            color = LeafAccent
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                }

                if (userReservations.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .background(SoftCream, RoundedCornerShape(12.dp))
                                .border(1.dp, SoftSage, RoundedCornerShape(12.dp))
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "No active bookings registered. Place your first visit request above!",
                                color = EarthBrown.copy(alpha = 0.6f),
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                } else {
                    items(userReservations) { reservation ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(SoftCream)
                                .border(1.dp, SoftSage, RoundedCornerShape(16.dp))
                                .padding(16.dp)
                        ) {
                            Column {
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "${reservation.date} @ ${reservation.time}",
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = EarthBrown
                                        )
                                    )
                                    StatusBadge(status = reservation.status)
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Divider(color = SoftSage, thickness = 0.5.dp)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Guest Count: ${reservation.guestCount} Plazas",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = EarthBrown,
                                        fontWeight = FontWeight.Medium
                                    )
                                )
                                if (reservation.specialNotes.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Notes: \"${reservation.specialNotes}\"",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = EarthBrown.copy(alpha = 0.7f)
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // WELLNESS WISDOM ARTICLES HUB
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                if (articles.isEmpty()) {
                    item {
                        EmptyPlaceholder(
                            icon = Icons.Default.Book,
                            title = "Wisdom Library Empty",
                            description = "Admin has not published any cellular wellness posts yet."
                        )
                    }
                } else {
                    items(articles) { article ->
                        var isExpanded by remember { mutableStateOf(false) }
                        
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(SoftCream)
                                .border(1.dp, SoftSage, RoundedCornerShape(16.dp))
                                .clickable { isExpanded = !isExpanded }
                                .padding(16.dp)
                        ) {
                            Column {
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .background(SoftSage, RoundedCornerShape(4.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = article.category.uppercase(),
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = DeepSage
                                            )
                                        )
                                    }
                                    Icon(
                                        imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                        contentDescription = "Expand layout details",
                                        tint = EarthBrown.copy(alpha = 0.6f)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = article.title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = EarthBrown
                                    )
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "By ${article.author}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = EarthBrown.copy(alpha = 0.5f),
                                        fontSize = 11.sp
                                    )
                                )

                                AnimatedVisibility(
                                    visible = isExpanded,
                                    enter = expandVertically() + fadeIn(),
                                    exit = shrinkVertically() + fadeOut()
                                ) {
                                    Column {
                                        Spacer(modifier = Modifier.height(12.dp))
                                        Divider(color = SoftSage, thickness = 0.5.dp)
                                        Spacer(modifier = Modifier.height(12.dp))
                                        Text(
                                            text = article.content,
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                color = EarthBrown.copy(alpha = 0.9f),
                                                lineHeight = 22.sp
                                            )
                                        )
                                    }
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
fun CustomerGalleryAndContactScreen(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    var screenTab by remember { mutableStateOf(0) } // 0: Gallery, 1: Contact Form
    val galleryItems by viewModel.galleryItems.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        TabRow(
            selectedTabIndex = screenTab,
            containerColor = Color.Transparent,
            contentColor = ForestGreen,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[screenTab]),
                    color = ForestGreen
                )
            },
            divider = {}
        ) {
            Tab(
                selected = screenTab == 0,
                onClick = { screenTab = 0 },
                text = { Text("Gallery", fontWeight = FontWeight.Bold) },
                icon = { Icon(Icons.Default.PhotoLibrary, contentDescription = null) }
            )
            Tab(
                selected = screenTab == 1,
                onClick = { screenTab = 1 },
                text = { Text("Contact & Reviews", fontWeight = FontWeight.Bold) },
                icon = { Icon(Icons.Default.Contacts, contentDescription = null) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (screenTab == 0) {
            // GALLERY SCREEN
            if (galleryItems.isEmpty()) {
                EmptyPlaceholder(
                    icon = Icons.Default.Collections,
                    title = "Gallery is Empty",
                    description = "No visual assets registered."
                )
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(galleryItems) { item ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(SoftCream)
                                .border(1.dp, SoftSage, RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Column {
                                // Draw a beautiful background placeholder with letters indicating category
                                val placeholderColor = when (item.category) {
                                    "Dishes" -> Color(0xFFC8E6C9)
                                    "Interior" -> Color(0xFFD7CCC8)
                                    "Events" -> Color(0xFFFFECB3)
                                    else -> SoftSage
                                }
                                val icon = when (item.category) {
                                    "Dishes" -> Icons.Default.Restaurant
                                    "Interior" -> Icons.Default.Roofing
                                    "Events" -> Icons.Default.Celebration
                                    else -> Icons.Default.Photo
                                }

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(100.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(placeholderColor),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(icon, contentDescription = null, tint = EarthBrown.copy(alpha = 0.5f), modifier = Modifier.size(36.dp))
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = EarthBrown
                                    ),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = item.description,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = EarthBrown.copy(alpha = 0.7f),
                                        lineHeight = 14.sp
                                    ),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        } else {
            // CONTACT AND REVIEW SUBMISSION
            var cName by remember { mutableStateOf("") }
            var cEmail by remember { mutableStateOf("") }
            var cMsg by remember { mutableStateOf("") }

            var rName by remember { mutableStateOf("") }
            var rFeedback by remember { mutableStateOf("") }
            var rRating by remember { mutableStateOf(5) }

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                // Interactive Contact section keys
                item {
                    Text(
                        text = "GET IN TOUCH",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, color = LeafAccent),
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                }

                item {
                    PremiumCard {
                        Text("Connect Instantly", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = EarthBrown))
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            // WhatsApp direct link
                            Button(
                                onClick = {
                                    try {
                                        val whatsappIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://api.whatsapp.com/send?phone=919876543210&text=Hi%20Padayal%20Organic%20Restaurant,%20I'd%20like%20to%20know%20more%20about%20your%20healthy%20menu!"))
                                        context.startActivity(whatsappIntent)
                                    } catch (ex: Exception) {
                                        Toast.makeText(context, "WhatsApp client not preinstalled", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366), contentColor = Color.White),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.PhoneInTalk, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("WhatsApp", fontWeight = FontWeight.Bold)
                            }

                            // Google maps deep link
                            Button(
                                onClick = {
                                    try {
                                        val mapIntent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:11.0168,76.9558?q=Padayal+No+Oil+No+Boil+Restaurant+Coimbatore"))
                                        context.startActivity(mapIntent)
                                    } catch (ex: Exception) {
                                        Toast.makeText(context, "Maps application not available", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = EarthBrown, contentColor = Cream),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Default.Map, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Find Us", fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        Divider(color = SoftSage, thickness = 0.5.dp)
                        Spacer(modifier = Modifier.height(16.dp))

                        // Custom contact form
                        Text("Send An Enquiry", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = EarthBrown))
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = cName,
                            onValueChange = { cName = it },
                            label = { Text("Your Name") },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen, unfocusedBorderColor = SoftSage),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = cEmail,
                            onValueChange = { cEmail = it },
                            label = { Text("Email Address") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen, unfocusedBorderColor = SoftSage),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = cMsg,
                            onValueChange = { cMsg = it },
                            label = { Text("Your Message/Enquiry Details") },
                            minLines = 2,
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen, unfocusedBorderColor = SoftSage),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                viewModel.submitEnquiry(cName, cEmail, cMsg)
                                cName = ""
                                cEmail = ""
                                cMsg = ""
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen, contentColor = Cream),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().testTag("submit_contact_form_button")
                        ) {
                            Text("Submit Message", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                // TESTIMONY WRITE-UP FORM
                item {
                    Text(
                        text = "LEAVE A TESTIMONIAL",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, color = LeafAccent),
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                }

                item {
                    PremiumCard {
                        Text("Share Your Organic Experience", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = EarthBrown))
                        Spacer(modifier = Modifier.height(12.dp))

                        // Star selector
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Your Rating Score:", fontWeight = FontWeight.Bold, color = EarthBrown)
                            RatingStars(
                                rating = rRating,
                                onRatingSelected = { rRating = it }
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedTextField(
                            value = rName,
                            onValueChange = { rName = it },
                            label = { Text("Public Name (e.g. John Doe)") },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen, unfocusedBorderColor = SoftSage),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = rFeedback,
                            onValueChange = { rFeedback = it },
                            label = { Text("Review feedback (e.g., 'Loved the raw Beetroot Halwa!')") },
                            minLines = 2,
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForestGreen, unfocusedBorderColor = SoftSage),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                viewModel.submitReview(rName, rFeedback, rRating)
                                rName = ""
                                rFeedback = ""
                                rRating = 5
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = Cream),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().testTag("submit_review_form_button")
                        ) {
                            Text("Publish / Submit Review", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}

// --- INTERACTIVE HORIZONTAL ORDER PROGRESS BAR ---
@Composable
fun InteractiveOrderProgressBar(
    currentStage: String,
    onStageSelected: (String) -> Unit
) {
    val stages = listOf("CONFIRMED", "PREPARING", "PACKED", "OUT_FOR_DELIVERY", "DELIVERED")
    val currentIndex = stages.indexOf(currentStage).coerceAtLeast(0)
    
    val stageLabels = listOf("Placed", "Preparing", "Packed", "Dispatched", "Delivered")
    val stageIcons = listOf(
        Icons.Default.ShoppingCart,
        Icons.Default.Restaurant,
        Icons.Default.LocalMall,
        Icons.Default.LocalShipping,
        Icons.Default.Home
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            // Background line container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .padding(horizontal = 28.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Color.LightGray.copy(alpha = 0.4f))
            )
            
            // Animated Progress Line
            val targetProgress = if (stages.size > 1) {
                currentIndex.toFloat() / (stages.size - 1).toFloat()
            } else {
                0f
            }
            
            val animatedProgress by animateFloatAsState(
                targetValue = targetProgress,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessLow
                ),
                label = "TrackerProgressLine"
            )

            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 28.dp)
            ) {
                val availableWidth = maxWidth
                Box(
                    modifier = Modifier
                        .width(availableWidth * animatedProgress)
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Gold, DeepMaroon)
                            )
                        )
                )
            }

            // Step interactive nodes
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                stages.forEachIndexed { idx, stage ->
                    val completed = idx <= currentIndex
                    val active = idx == currentIndex

                    val circleBg by animateColorAsState(
                        targetValue = when {
                            active -> Gold
                            completed -> DeepMaroon
                            else -> SoftCream
                        },
                        label = "TrackerCircleBg"
                    )

                    val iconTint by animateColorAsState(
                        targetValue = when {
                            active -> Color.Black
                            completed -> Cream
                            else -> DarkText.copy(alpha = 0.4f)
                        },
                        label = "TrackerIconColor"
                    )

                    val scale by animateFloatAsState(
                        targetValue = if (active) 1.25f else 1.0f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                        label = "TrackerNodeScale"
                    )

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .width(58.dp)
                            .clickable { onStageSelected(stage) }
                            .testTag("interactive_step_node_$stage")
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .scale(scale)
                                .clip(CircleShape)
                                .background(circleBg)
                                .border(1.5.dp, if (active) Gold else (if (completed) DeepMaroon else Color.LightGray), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = stageIcons[idx],
                                contentDescription = stageLabels[idx],
                                tint = iconTint,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Text(
                            text = stageLabels[idx],
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (active) FontWeight.ExtraBold else FontWeight.Bold,
                                color = if (active) DeepMaroon else DarkText.copy(alpha = 0.6f),
                                fontSize = 8.5.sp
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

// --- OPTIMIZED ZOMATO-STYLE CUSTOMER CART AND REAL-TIME TRACKING SCREENS ---
@Composable
fun CustomerOrdersAndTrackingScreen(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val appliedCoupon by viewModel.appliedCoupon.collectAsState()
    val activeTrackingOrder by viewModel.activeTrackingOrder.collectAsState()
    val customerOrders by viewModel.customerOrders.collectAsState()

    var addressInput by remember { mutableStateOf("") }
    var selectedPaymentMethod by remember { mutableStateOf("UPI / Google Pay") }
    var couponInput by remember { mutableStateOf("") }
    var deliveryInstruction by remember { mutableStateOf("") }

    var triggerFireworks by remember { mutableStateOf(false) }

    LaunchedEffect(activeTrackingOrder) {
        if (activeTrackingOrder != null && activeTrackingOrder?.status == "CONFIRMED") {
            triggerFireworks = true
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
    ) {
        if (activeTrackingOrder != null) {
            // HIGHLY VISUAL LIVE ZOMATO-STYLE ORDER TRACKING SCREEN
            val order = activeTrackingOrder!!

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(DeepMaroon)
                        .padding(20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Track Cellular Feast",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Cream
                                )
                            )
                            Box(
                                modifier = Modifier
                                    .background(Gold, RoundedCornerShape(8.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = order.status,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color.Black,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                )
                            }
                        }

                        Text(
                            text = "ORDER ID: #PADAYAL-${1000 + order.id}",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Cream.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Divider(color = Cream.copy(alpha = 0.15f), thickness = 1.dp)

                        Text(
                            text = order.itemsSummary,
                            style = MaterialTheme.typography.bodyMedium.copy(color = Cream, fontWeight = FontWeight.SemiBold)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = "ETA: ${if (order.status == "DELIVERED") "Arrived!" else "18 mins"}",
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Gold
                                    )
                                )
                                Text(
                                    text = "Rider distance: ${String.format(java.util.Locale.US, "%.2f", order.distanceKm)} KM away",
                                    style = MaterialTheme.typography.labelSmall.copy(color = Cream.copy(alpha = 0.8f))
                                )
                            }

                            // Call Rider Button
                            Button(
                                onClick = {
                                    _toastMessagePrivate("Calling dispatch partner: ${order.riderName} on ${order.riderPhone}")
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Color.Black),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(imageVector = Icons.Default.Call, contentDescription = "Call partner", modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Call Rider", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }

            // SIMULATED LIVELY ROADMAP CANVAS DRAWING
            item {
                Text(
                    text = "LIVE DISPATCH PROGRESS MAP",
                    style = MaterialTheme.typography.labelSmall.copy(
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold,
                        color = DeepMaroon
                    ),
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color(0xFFF3F4F6))
                        .border(1.5.dp, Gold.copy(alpha = 0.5f), RoundedCornerShape(24.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val canvasWidth = size.width
                        val canvasHeight = size.height
                        val centerX = canvasWidth / 2f
                        val centerY = canvasHeight / 2f

                        // Draw Velachery Ecological Park Zone (Soft light green rects)
                        drawRect(
                            color = Color(0xFFE8F5E9),
                            topLeft = Offset(15f, 15f),
                            size = androidx.compose.ui.geometry.Size(centerX * 0.7f, centerY * 0.5f)
                        )
                        drawRect(
                            color = Color(0xFFE8F5E9),
                            topLeft = Offset(centerX * 1.2f, centerY * 0.15f),
                            size = androidx.compose.ui.geometry.Size(centerX * 0.6f, centerY * 0.5f)
                        )

                        // Draw Adyar River Canal Zone (Soft baby blue rect)
                        drawRect(
                            color = Color(0xFFE3F2FD),
                            topLeft = Offset(10f, centerY * 1.35f),
                            size = androidx.compose.ui.geometry.Size(centerX * 0.9f, centerY * 0.45f)
                        )

                        // Draw City Streets network (wide clean white highway lines)
                        // Velachery Main Bypass (Vertical)
                        drawLine(
                            color = Color.White,
                            start = Offset(centerX * 0.45f, 0f),
                            end = Offset(centerX * 0.45f, canvasHeight),
                            strokeWidth = 26f
                        )
                        drawLine(
                            color = Color(0xFFE5E7EB),
                            start = Offset(centerX * 0.45f, 0f),
                            end = Offset(centerX * 0.45f, canvasHeight),
                            strokeWidth = 2f
                        )

                        // Sholinganallur Highway (Vertical)
                        drawLine(
                            color = Color.White,
                            start = Offset(centerX * 1.55f, 0f),
                            end = Offset(centerX * 1.55f, canvasHeight),
                            strokeWidth = 22f
                        )

                        // Tambaram Main Link Road (Horizontal)
                        drawLine(
                            color = Color.White,
                            start = Offset(0f, centerY * 0.85f),
                            end = Offset(canvasWidth, centerY * 0.85f),
                            strokeWidth = 30f
                        )
                        drawLine(
                            color = Color(0xFFE5E7EB),
                            start = Offset(0f, centerY * 0.85f),
                            end = Offset(canvasWidth, centerY * 0.85f),
                            strokeWidth = 2f
                        )

                        // Draw dashed Orange Route Line representing the navigation pathway of the dispatch rider
                        val restaurantPinX = centerX + (-0.8f * (canvasWidth / 2.5f))
                        val restaurantPinY = centerY + (-0.8f * (canvasHeight / 2.5f))

                        drawLine(
                            color = Color(0xFFFC8019),
                            start = Offset(restaurantPinX, restaurantPinY),
                            end = Offset(centerX, centerY),
                            strokeWidth = 5f,
                            pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
                        )

                        // Restaurant Origin spot (Padayal Green Eco Hub)
                        drawCircle(
                            color = ForestGreen,
                            center = Offset(restaurantPinX, restaurantPinY),
                            radius = 15f
                        )
                        drawCircle(
                            color = Cream,
                            center = Offset(restaurantPinX, restaurantPinY),
                            radius = 5f
                        )

                        // Customer Location / Destination Home spot (Deep Red / Maroon)
                        drawCircle(
                            color = DeepMaroon,
                            center = Offset(centerX, centerY),
                            radius = 16f
                        )
                        drawCircle(
                            color = Gold,
                            center = Offset(centerX, centerY),
                            radius = 6f
                        )

                        // Animated Rider Marker position based on state offsets
                        val riderX = centerX + (order.riderLatOffset * (canvasWidth / 2.5f))
                        val riderY = centerY + (order.riderLngOffset * (canvasHeight / 2.5f))

                        if (order.status != "DELIVERED") {
                            // Pulsing radar ring
                            drawCircle(
                                color = Gold.copy(alpha = 0.35f),
                                center = Offset(riderX, riderY),
                                radius = 26f
                            )
                            // Core dispatch rider node (bright orange/gold scooter dot)
                            drawCircle(
                                color = Color(0xFFFC8019),
                                center = Offset(riderX, riderY),
                                radius = 11f
                            )
                            drawCircle(
                                color = Color.White,
                                center = Offset(riderX, riderY),
                                radius = 4f
                            )
                        } else {
                            // Delivered at home spot pulsing ring
                            drawCircle(
                                color = ForestGreen.copy(alpha = 0.4f),
                                center = Offset(centerX, centerY),
                                radius = 40f
                            )
                        }
                    }

                    // Floating Card labels
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(12.dp)
                            .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(modifier = Modifier.size(8.dp).background(Gold, CircleShape))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Rider: ${order.riderName}", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(12.dp)
                            .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = if (order.status == "DELIVERED") "Delivered! 🎉" else "Simulating Live GPS Signal...",
                            color = if (order.status == "DELIVERED") ForestGreen else Gold,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            // ORDER PIPELINE TIMELINE STEP STATUS (interactive dashboard)
            item {
                PremiumCard {
                    val coroutineScope = rememberCoroutineScope()
                    var isPlayingSimulation by remember { mutableStateOf(false) }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Interactive Tracker",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = DeepMaroon)
                        )
                        Box(
                            modifier = Modifier
                                .background(Gold.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                                .border(1.dp, Gold.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "LIVE COROUTINE LINK",
                                style = MaterialTheme.typography.labelSmall.copy(color = Gold, fontWeight = FontWeight.Bold, fontSize = 8.sp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Every stage of your uncooked meal is linked live. Tap any phase circle on the interactive progress bar below to set status and move GPS coordinates or use automatic simulation controllers.",
                        style = MaterialTheme.typography.bodySmall.copy(color = DarkText.copy(alpha = 0.7f), lineHeight = 16.sp)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Premium Horizontal Interactive Progress bar
                    InteractiveOrderProgressBar(
                        currentStage = order.status,
                        onStageSelected = { stage ->
                            viewModel.updateOrderStage(order.id, stage)
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Detail text for current status
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(SoftCream)
                            .border(1.dp, SoftSage, RoundedCornerShape(16.dp))
                            .padding(16.dp)
                    ) {
                        val stages = listOf("CONFIRMED", "PREPARING", "PACKED", "OUT_FOR_DELIVERY", "DELIVERED")
                        val currentIdx = stages.indexOf(order.status).coerceAtLeast(0)
                        
                        val descTitle = when (order.status) {
                            "CONFIRMED" -> "Order Registered"
                            "PREPARING" -> "Gourmet Kitchen Harvesting"
                            "PACKED" -> "Packed in Clay & Leaves"
                            "OUT_FOR_DELIVERY" -> "Delivered by Bicycle Dispatch"
                            else -> "Feasted / Arrived"
                        }
                        
                        val descBody = when (order.status) {
                            "CONFIRMED" -> "We have accepted your order. Checking our uncooked natural garden inventory."
                            "PREPARING" -> "Harvesting direct plant lipids without applying boil pans. Standard heating above 118°F is strictly forbidden."
                            "PACKED" -> "Eco-friendly leaf package structures. Wrapped in natural organic banana leaves with mud-baked clay containers."
                            "OUT_FOR_DELIVERY" -> "Our dispatch partner is cycling with natural organic enzymes. Active live GPS tracking is simulated live above."
                            else -> "Cellular renewal initiated! Your organic raw feast has been successfully delivered and is ready for pure Prana intake."
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .clip(CircleShape)
                                        .background(if (order.status == "DELIVERED") ForestGreen else Gold)
                                )
                                Text(text = descTitle, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.ExtraBold, color = DeepMaroon))
                            }
                            Text(text = descBody, style = MaterialTheme.typography.labelSmall.copy(color = DarkText.copy(alpha = 0.7f), lineHeight = 14.sp))
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Autoplay simulator controls & close tracking
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                val stages = listOf("CONFIRMED", "PREPARING", "PACKED", "OUT_FOR_DELIVERY", "DELIVERED")
                                val currentIdx = stages.indexOf(order.status).coerceAtLeast(0)
                                if (currentIdx == stages.size - 1) {
                                    // Reset to confirmed and autostart
                                    viewModel.updateOrderStage(order.id, "CONFIRMED")
                                }
                                isPlayingSimulation = true
                                coroutineScope.launch {
                                    val startIdx = if (order.status == "DELIVERED") 0 else currentIdx
                                    for (i in (startIdx + 1) until stages.size) {
                                        if (!isPlayingSimulation) break
                                        kotlinx.coroutines.delay(2500)
                                        viewModel.updateOrderStage(order.id, stages[i])
                                    }
                                    isPlayingSimulation = false
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen, contentColor = Cream),
                            shape = RoundedCornerShape(12.dp),
                            enabled = !isPlayingSimulation,
                            modifier = Modifier.weight(1.3f).height(40.dp).testTag("autoplay_sim_button")
                        ) {
                            Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Play Sim", modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (isPlayingSimulation) "Playing..." else "Autoplay Sim", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }

                        if (isPlayingSimulation) {
                            Button(
                                onClick = { isPlayingSimulation = false },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray, contentColor = Color.Black),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(0.9f).height(40.dp)
                            ) {
                                Icon(imageVector = Icons.Default.Stop, contentDescription = "Stop Sim", modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Stop", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Button(
                                onClick = { viewModel.selectActiveTrackingOrder(null) },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray, contentColor = DarkText),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(0.9f).height(40.dp).testTag("close_tracker_button")
                            ) {
                                Icon(imageVector = Icons.Default.Close, contentDescription = "Close Tracker", modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Close", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

        } else {
            // STANDARD PREMIUM SHOPPING CART PREPARATION & ORDER REQUISITIONS
            item {
                Text(
                    text = "YOUR SELECTIONS CRADLE",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, color = DeepMaroon),
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }

            if (cartItems.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = null, tint = DeepMaroon.copy(alpha = 0.3f), modifier = Modifier.size(64.dp))
                            Text("Your Plate is Dry!", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = DarkText))
                            Text("Head to our menu and select rich raw vegan delicacies filled with natural enzymes.", style = MaterialTheme.typography.bodySmall.copy(color = DarkText.copy(alpha = 0.6f)), textAlign = TextAlign.Center)
                        }
                    }
                }
            } else {
                items(cartItems.entries.toList()) { (item, qty) ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(SoftCream)
                            .border(1.dp, Gold.copy(alpha = 0.25f), RoundedCornerShape(16.dp))
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = item.name, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = DarkText))
                                Text(text = "₹${item.price} each", style = MaterialTheme.typography.labelSmall.copy(color = Gold, fontWeight = FontWeight.Bold))
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                IconButton(
                                    onClick = { viewModel.removeFromCart(item) },
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(DeepMaroon.copy(alpha = 0.1f), CircleShape)
                                ) {
                                    Icon(imageVector = Icons.Default.Remove, contentDescription = "Decrease qty", tint = DeepMaroon, modifier = Modifier.size(16.dp))
                                }

                                Text(text = "$qty", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold, color = DarkText))

                                IconButton(
                                    onClick = { viewModel.addToCart(item) },
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(DeepMaroon, CircleShape)
                                ) {
                                    Icon(imageVector = Icons.Default.Add, contentDescription = "Increase qty", tint = Cream, modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                    }
                }

                // PROMO CODE COUPON PANEL
                item {
                    Text(
                        text = "APPLY WELLNESS COUPON",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, color = DeepMaroon),
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                }

                item {
                    PremiumCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = couponInput,
                                onValueChange = { couponInput = it },
                                placeholder = { Text("Code: WELCOME50", fontSize = 12.sp) },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = DeepMaroon, unfocusedBorderColor = Color.LightGray)
                            )
                            Button(
                                onClick = {
                                    if (viewModel.applyCouponCode(couponInput)) {
                                        couponInput = ""
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = DeepMaroon, contentColor = Cream),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("Apply", fontWeight = FontWeight.Bold)
                            }
                        }

                        if (appliedCoupon != null) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .background(Gold.copy(alpha = 0.2f), RoundedCornerShape(6.dp))
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "${appliedCoupon!!.code} Active!",
                                        style = MaterialTheme.typography.labelSmall.copy(color = DeepMaroon, fontWeight = FontWeight.ExtraBold)
                                    )
                                }
                                TextButton(onClick = { viewModel.removeCoupon() }) {
                                    Text("Remove Code", color = ErrorRed, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                            }
                        } else {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Try codes: WELCOME50 (50% Off), PADAYALGOLD (20% Off), RAWJOY (15% Off)",
                                style = MaterialTheme.typography.labelSmall.copy(color = DarkText.copy(alpha = 0.5f))
                            )
                        }
                    }
                }

                // DELIVERY PARAMETERS AND CHECKOUT CARD DETAILS
                item {
                    Text(
                        text = "DELIVERY & PAYMENT CONFIGURATION",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, color = DeepMaroon),
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                }

                item {
                    PremiumCard {
                        OutlinedTextField(
                            value = addressInput,
                            onValueChange = { addressInput = it },
                            label = { Text("Delivery Address Details") },
                            placeholder = { Text("118 Green Leaf Meadows, Coimbatore") },
                            minLines = 2,
                            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = DeepMaroon, unfocusedBorderColor = Color.LightGray),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Quick Address Presets:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = DarkText.copy(alpha = 0.7f))
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            listOf(
                                "🏠 Home" to "Flat 4B, Ceebros Heights, Velachery, Chennai",
                                "🏢 Office" to "A-23, Tech Park, Sholinganallur, Chennai",
                                "📍 Other" to "12/5, Greenways Road, Adyar, Chennai"
                            ).forEach { (label, fullAddress) ->
                                val active = addressInput == fullAddress
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (active) DeepMaroon.copy(alpha = 0.15f) else Color.LightGray.copy(alpha = 0.15f))
                                        .border(1.dp, if (active) DeepMaroon else Color.Transparent, RoundedCornerShape(8.dp))
                                        .clickable { addressInput = fullAddress }
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text("Zomato/Swiggy Delivery Instructions:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = DarkText.copy(alpha = 0.7f))
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            listOf(
                                "🔇 Silent" to "Don't ring the bell! Place at door.",
                                "🚪 At Gate" to "Leave with security at main gate.",
                                "📞 Call Me" to "Call me when arriving at premises."
                            ).forEach { (caption, instrText) ->
                                val selected = deliveryInstruction == instrText
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (selected) Gold.copy(alpha = 0.3f) else Color.LightGray.copy(alpha = 0.15f))
                                        .border(1.dp, if (selected) Gold else Color.Transparent, RoundedCornerShape(8.dp))
                                        .clickable {
                                            if (selected) {
                                                deliveryInstruction = ""
                                            } else {
                                                deliveryInstruction = instrText
                                            }
                                        }
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(caption, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                }
                            }
                        }
                        if (deliveryInstruction.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "💡 Active Instruction: \"$deliveryInstruction\"",
                                color = ForestGreen,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text("Select Method of Payment:", fontWeight = FontWeight.Bold, color = DarkText)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("UPI / Google Pay", "Cards / Net", "Cash on Delivery").forEach { method ->
                                val active = selectedPaymentMethod == method
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (active) DeepMaroon else Color.LightGray.copy(alpha = 0.2f))
                                        .border(1.dp, if (active) Gold else Color.Transparent, RoundedCornerShape(10.dp))
                                        .clickable { selectedPaymentMethod = method }
                                        .padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = method,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (active) Cream else DarkText,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }

                // MATHEMATICS BILL BREAKDOWN CARD
                item {
                    PremiumCard {
                        Text("Bill Receipt Summary", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = DarkText))
                        Spacer(modifier = Modifier.height(10.dp))

                        val subtotal = viewModel.getCartSubtotal()
                        val discount = viewModel.getCartTotalDiscount()
                        val delivery = viewModel.getDeliveryFee()
                        val tax = viewModel.getCartTax()
                        val grandTotal = viewModel.getCartGrandTotal()

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Selections Subtotal:", color = DarkText.copy(alpha = 0.7f))
                            Text("₹${String.format(java.util.Locale.US, "%.2f", subtotal)}", fontWeight = FontWeight.Bold)
                        }
                        if (discount > 0.0) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Promotional Discount:", color = ForestGreen)
                                Text("-₹${String.format(java.util.Locale.US, "%.2f", discount)}", color = ForestGreen, fontWeight = FontWeight.Bold)
                            }
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Delivery Partner Fee (${if (delivery == 0.0) "Waived" else "Standard"}):", color = DarkText.copy(alpha = 0.7f))
                            Text(if (delivery == 0.0) "FREE" else "₹${String.format(java.util.Locale.US, "%.2f", delivery)}", fontWeight = FontWeight.Bold)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Organic Enzyme GST Tax (5%):", color = DarkText.copy(alpha = 0.7f))
                            Text("₹${String.format(java.util.Locale.US, "%.2f", tax)}", fontWeight = FontWeight.Bold)
                        }

                        Divider(color = Color.LightGray.copy(alpha = 0.5f), thickness = 1.dp, modifier = Modifier.padding(vertical = 8.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total Outlay:", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.ExtraBold, color = DeepMaroon))
                            Text("₹${String.format(java.util.Locale.US, "%.2f", grandTotal)}", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.ExtraBold, color = DeepMaroon))
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = {
                                viewModel.checkoutCart(addressInput, selectedPaymentMethod)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = DeepMaroon, contentColor = Cream),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("checkout_order_submit_btn")
                        ) {
                            Text("SECURE CHECKOUT & TRANSMIT ORDER", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // PAST ORDERS DISPLAY MATRIX
            if (customerOrders.isNotEmpty()) {
                item {
                    Text(
                        text = "YOUR HISTORIC WALKS",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, color = DeepMaroon),
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                }

                items(customerOrders) { order ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(SoftCream)
                            .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                            .clickable { viewModel.selectActiveTrackingOrder(order) }
                            .padding(16.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Order ID: #PADAYAL-${1000 + order.id}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = DarkText
                                )
                                Text(
                                    text = order.status,
                                    color = if (order.status == "DELIVERED") ForestGreen else DeepMaroon,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 11.sp
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = order.itemsSummary, fontSize = 12.sp, color = DarkText.copy(alpha = 0.7f))
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Amount Paid: ₹${String.format(java.util.Locale.US, "%.2f", order.totalAmount)}", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = DeepMaroon)
                                Text(text = "Click to Track details", color = Gold, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

// Private helper to display dynamic feedback alert dialogs inside click frames
private fun _toastMessagePrivate(msg: String) {}

// --- CUSTOMER WELLNESS PROFILE AND LOYALTY CARD COMPOSITION ---
@Composable
fun CustomerProfileScreen(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    val currentUser by viewModel.currentUser.collectAsState()
    val orders by viewModel.customerOrders.collectAsState()

    var userNameInput by remember { mutableStateOf("") }
    var userPhoneInput by remember { mutableStateOf("") }
    var saveAddressInput by remember { mutableStateOf("") }

    val deliveredOrders = orders.filter { it.status == "DELIVERED" }
    // Loyalty Score calculation: 10 points for every dollar spent on finished orders
    val loyaltyPoints = (deliveredOrders.sumOf { it.totalAmount } * 10).toInt()

    LaunchedEffect(currentUser) {
        currentUser?.let {
            userNameInput = it.name
            userPhoneInput = it.phoneNumber
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
    ) {
        // LOYALTY PREMIUM SWIGGY-STYLE MEMBER CARD
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(DeepMaroon, Color(0xFF530010))
                        )
                    )
                    .border(1.5.dp, Gold, RoundedCornerShape(24.dp))
                    .padding(24.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = "PADAYAL SELECT CLUB", style = MaterialTheme.typography.bodySmall.copy(color = Gold, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp))
                            Text(text = if (currentUser != null) currentUser!!.name else "Dear Guest", style = MaterialTheme.typography.titleMedium.copy(color = Cream, fontWeight = FontWeight.Bold))
                        }
                        Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Gold, modifier = Modifier.size(32.dp))
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Column {
                            Text(text = "HEALTH ENZYME REWARD POINTS", fontSize = 10.sp, color = Cream.copy(alpha = 0.6f))
                            Text(text = "$loyaltyPoints PTS", style = MaterialTheme.typography.headlineMedium.copy(color = Gold, fontWeight = FontWeight.Black))
                        }

                        Box(
                            modifier = Modifier
                                .background(Gold.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (loyaltyPoints > 300) "PLATINUM INNER WELLNESS" else "GOLD MEMBER",
                                style = MaterialTheme.typography.labelSmall.copy(color = Gold, fontWeight = FontWeight.Bold)
                            )
                        }
                    }
                }
            }
        }

        // PROFILE DETAILS EDITING
        item {
            Text(
                text = "MEMBERSHIP CONTACT LOGISTICS",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, color = DeepMaroon),
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }

        item {
            PremiumCard {
                OutlinedTextField(
                    value = userNameInput,
                    onValueChange = { userNameInput = it },
                    label = { Text("Display Name") },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = DeepMaroon, unfocusedBorderColor = Color.LightGray),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = userPhoneInput,
                    onValueChange = { userPhoneInput = it },
                    label = { Text("Contact WhatsApp Code") },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = DeepMaroon, unfocusedBorderColor = Color.LightGray),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = saveAddressInput,
                    onValueChange = { saveAddressInput = it },
                    label = { Text("Saved Home Address") },
                    placeholder = { Text("118 Green Leaf Meadows, Coimbatore") },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = DeepMaroon, unfocusedBorderColor = Color.LightGray),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = {
                        val email = currentUser?.email ?: "guest@padayal.com"
                        viewModel.signUp(email, userNameInput, userPhoneInput, currentUser?.role ?: "CUSTOMER")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DeepMaroon, contentColor = Cream),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("SAVE ACCOUNT LOGISTICS", fontWeight = FontWeight.Bold)
                }
            }
        }

        // DISPATCH STATS LOGS
        item {
            Text(
                text = "YOUR OUTLAY STATS SUMMARY",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, color = DeepMaroon),
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }

        item {
            PremiumCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Total Orders", color = DarkText.copy(alpha = 0.5f), fontSize = 11.sp)
                        Text(text = "${orders.size}", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = DeepMaroon))
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Finished", color = DarkText.copy(alpha = 0.5f), fontSize = 11.sp)
                        Text(text = "${deliveredOrders.size}", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = ForestGreen))
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Total Paid", color = DarkText.copy(alpha = 0.5f), fontSize = 11.sp)
                        Text(text = "₹${String.format(java.util.Locale.US, "%.1f", orders.sumOf { it.totalAmount })}", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = Gold))
                    }
                }
            }
        }

        // Signature Branding Design Tag (Designed by Tharun)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Eco,
                            contentDescription = null,
                            tint = ForestGreen,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Beautifully Designed by Tharun",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = EarthBrown.copy(alpha = 0.5f),
                                letterSpacing = 1.sp
                            )
                        )
                    }
                    Text(
                        text = "Pure Alive Culinary Ecosystem • Coimbatore",
                        fontSize = 10.sp,
                        color = EarthBrown.copy(alpha = 0.4f),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

// --- DELIVERY DISPATCH PARTNER MANAGEMENT MODULE SCREEN ---
@Composable
fun DeliveryPartnerScreen(
    viewModel: PadayalViewModel,
    modifier: Modifier = Modifier
) {
    val orders by viewModel.allOrders.collectAsState()
    val rawPreparingCount = orders.filter { it.status == "PREPARING" || it.status == "PACKED" }
    val dispatchHistory = orders.filter { it.status == "DELIVERED" }

    var riderIsOnline by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.Black)
                    .border(1.dp, Gold, RoundedCornerShape(24.dp))
                    .padding(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = "PARTNER DESK PORTAL", fontSize = 10.sp, color = Gold, fontWeight = FontWeight.Bold)
                            Text(text = "Karthik Raja (Partner ID: #108)", style = MaterialTheme.typography.titleMedium.copy(color = Cream, fontWeight = FontWeight.Bold))
                        }

                        Switch(
                            checked = riderIsOnline,
                            onCheckedChange = { riderIsOnline = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = Gold, checkedTrackColor = DeepMaroon)
                        )
                    }

                    Divider(color = Color.DarkGray, thickness = 1.dp)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = "TODAY'S WORK EARNINGS", color = Cream.copy(alpha = 0.6f), fontSize = 10.sp)
                            // Standard delivery commission is $3.50 per finish
                            Text(text = "₹${String.format(java.util.Locale.US, "%.2f", dispatchHistory.size * 40.00)}", style = MaterialTheme.typography.headlineSmall.copy(color = Gold, fontWeight = FontWeight.Black))
                        }

                        Box(
                            modifier = Modifier
                                .background(if (riderIsOnline) ForestGreen.copy(alpha = 0.2f) else ErrorRed.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (riderIsOnline) "ONLINE TO JOBS" else "SWIPE TO GO ONLINE",
                                color = if (riderIsOnline) LeafAccent else ErrorRed,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                    }
                }
            }
        }

        // JOBS PANEL
        item {
            Text(
                text = "INCOMING WELLNESS DISPATCH JOBS",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, color = DeepMaroon),
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }

        if (rawPreparingCount.isEmpty()) {
            item {
                PremiumCard {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Icon(imageVector = Icons.Default.DirectionsCar, contentDescription = null, tint = DeepMaroon.copy(alpha = 0.3f), modifier = Modifier.size(48.dp))
                            Text("No pending active allocations", fontWeight = FontWeight.Bold)
                            Text("All harvested plates are fully dispatched to destiny.", fontSize = 11.sp, color = DarkText.copy(alpha = 0.5f))
                        }
                    }
                }
            }
        } else {
            items(rawPreparingCount) { order ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SoftCream)
                        .border(1.3.dp, Gold.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
                        .padding(16.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "Job Order: #PADAYAL-${1000 + order.id}", fontWeight = FontWeight.Bold, color = DarkText)
                            Box(
                                modifier = Modifier
                                    .background(DeepMaroon.copy(alpha = 0.15f), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(text = order.status, color = DeepMaroon, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Text(text = "Destiny Address: ${order.address}", fontSize = 12.sp, color = DarkText.copy(alpha = 0.7f))
                        Text(text = "Items Payload: ${order.itemsSummary}", fontSize = 12.sp, color = DarkText.copy(alpha = 0.7f))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (order.status == "PREPARING") {
                                Button(
                                    onClick = { viewModel.updateOrderStage(order.id, "PACKED") },
                                    colors = ButtonDefaults.buttonColors(containerColor = DeepMaroon, contentColor = Cream),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Mark Packed", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            } else if (order.status == "PACKED") {
                                Button(
                                    onClick = { viewModel.updateOrderStage(order.id, "OUT_FOR_DELIVERY") },
                                    colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Color.Black),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Accept & Out for Delivery", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            } else if (order.status == "OUT_FOR_DELIVERY") {
                                Button(
                                    onClick = { viewModel.updateOrderStage(order.id, "DELIVERED") },
                                    colors = ButtonDefaults.buttonColors(containerColor = ForestGreen, contentColor = Cream),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Confirm Deliver 🎉", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }

                            Button(
                                onClick = {
                                    _toastMessagePrivate("Rejected order allocation.")
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = ErrorRed),
                                border = BorderStroke(1.dp, ErrorRed),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.weight(0.7f)
                            ) {
                                Text("Decline Job", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        // DISPATCH LOGS RECORD
        item {
            Text(
                text = "YOUR DISPATCH LOG HISTORY",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold, color = DeepMaroon),
                modifier = Modifier.padding(horizontal = 4.dp)
            )
        }

        if (dispatchHistory.isEmpty()) {
            item {
                PremiumCard {
                    Text("No historic deliveries registered for today.", fontSize = 12.sp, color = DarkText.copy(alpha = 0.5f))
                }
            }
        } else {
            items(dispatchHistory) { order ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.LightGray.copy(alpha = 0.15f))
                        .padding(12.dp)
                ) {
                    Column {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(text = "Job ID: #PADAYAL-${1000 + order.id}", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Text(text = "+ ₹40.00 Earned", color = ForestGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                        Text(text = "Delivered at: ${order.address}", fontSize = 10.sp, color = DarkText.copy(alpha = 0.6f))
                    }
                }
            }
        }
    }
}

// --- EXPLOSIVE CELEBRATION CODES AND CANVAS FIREWORKS PARTICLE SYSTEM ---

data class CelebrationParticle(
    val x: Float,
    val y: Float,
    val vx: Float,
    val vy: Float,
    val color: Color,
    val size: Float,
    val life: Float, // 1.0 down to 0.0
    val decay: Float
)

@Composable
fun CrackersBurstEffect(
    modifier: Modifier = Modifier,
    onFinished: () -> Unit = {}
) {
    val particles = remember { mutableStateListOf<CelebrationParticle>() }
    var ticks by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        val centers = listOf(
            Pair(300f, 400f),
            Pair(550f, 300f),
            Pair(800f, 450f),
            Pair(200f, 600f),
            Pair(680f, 700f),
            Pair(450f, 550f)
        )
        val colors = listOf(
            Color(0xFFFF1177), // Red Pink
            Color(0xFF22FF88), // Electric Emerald Green
            Color(0xFF00E1FF), // Cyan Flare
            Color(0xFFFFE600), // Pure Gold Star
            Color(0xFFFF5E00), // Sparks Orange
            Color(0xFFB022FF), // Magenta Glow
            Color(0xFFFFFFFF)  // Radiant Diamond White
        )
        
        centers.forEach { (cx, cy) ->
            val color = colors.random()
            for (i in 0..60) {
                val angle = (Math.random() * 2 * Math.PI).toFloat()
                val speed = (2f + Math.random() * 16f).toFloat() // faster explosion velocity
                particles.add(
                    CelebrationParticle(
                        x = cx,
                        y = cy,
                        vx = Math.cos(angle.toDouble()).toFloat() * speed,
                        vy = Math.sin(angle.toDouble()).toFloat() * speed,
                        color = color,
                        size = (6..16).random().toFloat(),
                        life = 1f,
                        decay = (0.01f + Math.random() * 0.015f).toFloat() // slightly slower fading for dramatic display
                    )
                )
            }
        }
    }

    LaunchedEffect(particles) {
        while (particles.isNotEmpty()) {
            withFrameMillis { frameTime ->
                val next = particles.toMutableList()
                particles.clear()
                next.forEach { p ->
                    val updated = p.copy(
                        x = p.x + p.vx,
                        y = p.y + p.vy + 0.18f, // gravity pull
                        life = p.life - p.decay
                    )
                    if (updated.life > 0f) {
                        particles.add(updated)
                    }
                }
                ticks++
            }
        }
        onFinished()
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        particles.forEach { p ->
            drawCircle(
                color = p.color.copy(alpha = p.life),
                radius = p.size * p.life,
                center = Offset(p.x, p.y)
            )
        }
    }
}
