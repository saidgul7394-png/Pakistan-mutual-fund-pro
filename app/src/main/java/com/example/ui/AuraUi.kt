package com.example.ui

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.*
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.pow

// Premium Colors for Pakistan Mutual Funds Pro
val NavyPrimary = Color(0xFF0F1E36)
val NavyDark = Color(0xFF081121)
val JadeGreen = Color(0xFF10B981)
val GoldAccent = Color(0xFFFBBF24)
val ConventionalBlue = Color(0xFF2563EB)
val LightSlate = Color(0xFFF8FAFC)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuraApp(viewModel: AuraViewModel) {
    var currentTab by remember { mutableStateOf("dashboard") }
    var activeSubSection by remember { mutableStateOf("none") } // "calculators", "amcs", "watchlist", "alerts", "settings"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(JadeGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.TrendingUp,
                                contentDescription = "App Logo Icon",
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Column {
                            Text(
                                text = "PAKISTAN MUTUAL FUNDS PRO",
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.5.sp,
                                fontSize = 16.sp,
                                color = NavyPrimary
                            )
                            Text(
                                text = "Smart Investing for Pakistan",
                                style = MaterialTheme.typography.labelSmall,
                                color = JadeGreen,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                },
                actions = {
                    val notifications by viewModel.notifications.collectAsStateWithLifecycle()
                    var showNotificationDialog by remember { mutableStateOf(false) }

                    Box(modifier = Modifier.padding(end = 8.dp)) {
                        IconButton(onClick = { showNotificationDialog = true }) {
                            Icon(
                                imageVector = if (notifications.isNotEmpty()) Icons.Default.NotificationsActive else Icons.Default.Notifications,
                                contentDescription = "Notifications Board",
                                tint = if (notifications.isNotEmpty()) JadeGreen else NavyPrimary
                            )
                        }
                    }

                    if (showNotificationDialog) {
                        NotificationsDialog(
                            notifications = notifications,
                            onDismiss = { showNotificationDialog = false },
                            onClear = { viewModel.clearNotifications() }
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = NavyPrimary
                ),
                modifier = Modifier.shadow(2.dp)
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp,
                windowInsets = WindowInsets.navigationBars
            ) {
                NavigationBarItem(
                    selected = currentTab == "dashboard" && activeSubSection == "none",
                    onClick = {
                        currentTab = "dashboard"
                        activeSubSection = "none"
                    },
                    icon = { Icon(Icons.Filled.Dashboard, contentDescription = "Dashboard") },
                    label = { Text("Home", fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = JadeGreen,
                        indicatorColor = JadeGreen
                    )
                )
                NavigationBarItem(
                    selected = currentTab == "funds",
                    onClick = {
                        currentTab = "funds"
                        activeSubSection = "none"
                    },
                    icon = { Icon(Icons.Filled.AccountBalance, contentDescription = "Mutual Funds Catalog") },
                    label = { Text("Funds", fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = JadeGreen,
                        indicatorColor = JadeGreen
                    )
                )
                NavigationBarItem(
                    selected = currentTab == "portfolio",
                    onClick = {
                        currentTab = "portfolio"
                        activeSubSection = "none"
                    },
                    icon = { Icon(Icons.Filled.PieChart, contentDescription = "My Portfolio") },
                    label = { Text("Portfolio", fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = JadeGreen,
                        indicatorColor = JadeGreen
                    )
                )
                NavigationBarItem(
                    selected = currentTab == "ai",
                    onClick = {
                        currentTab = "ai"
                        activeSubSection = "none"
                    },
                    icon = { Icon(Icons.Filled.Psychology, contentDescription = "Investment AI Chat") },
                    label = { Text("AI Advisor", fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = JadeGreen,
                        indicatorColor = JadeGreen
                    )
                )
                NavigationBarItem(
                    selected = activeSubSection != "none",
                    onClick = {
                        activeSubSection = "calculators"
                    },
                    icon = { Icon(Icons.Filled.MoreHoriz, contentDescription = "More Tools") },
                    label = { Text("Tools", fontWeight = FontWeight.Bold) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = JadeGreen,
                        indicatorColor = JadeGreen
                    )
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(LightSlate)
                .padding(innerPadding)
        ) {
            if (activeSubSection != "none") {
                ToolsLayout(
                    activeSection = activeSubSection,
                    onSectionSelect = { activeSubSection = it },
                    viewModel = viewModel
                )
            } else {
                when (currentTab) {
                    "dashboard" -> DashboardTab(viewModel, onNavigateToSection = { activeSubSection = it })
                    "funds" -> MutualFundsTab(viewModel)
                    "portfolio" -> PortfolioTab(viewModel)
                    "ai" -> AiAssistantTab(viewModel)
                }
            }
        }
    }
}

// --- Notifications Dialog ---
@Composable
fun NotificationsDialog(
    notifications: List<String>,
    onDismiss: () -> Unit,
    onClear: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.Notifications, contentDescription = null, tint = JadeGreen)
                Text("Alerts & Notifications", fontWeight = FontWeight.Bold, color = NavyPrimary)
            }
        },
        text = {
            if (notifications.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = JadeGreen.copy(alpha = 0.5f), modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("No active notifications", color = Color.Gray, fontSize = 14.sp)
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 300.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(notifications) { notif ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(1.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = notif,
                                fontSize = 13.sp,
                                color = NavyPrimary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close", color = NavyPrimary)
            }
        },
        dismissButton = {
            if (notifications.isNotEmpty()) {
                TextButton(onClick = {
                    onClear()
                    onDismiss()
                }) {
                    Text("Clear All", color = Color.Red)
                }
            }
        }
    )
}

// --- Home Dashboard Tab ---
@Composable
fun DashboardTab(
    viewModel: AuraViewModel,
    onNavigateToSection: (String) -> Unit
) {
    val economy by viewModel.economy.collectAsStateWithLifecycle()
    val funds by viewModel.funds.collectAsStateWithLifecycle()
    val marketNews by viewModel.marketNews.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Live Rates scrolling banner
        item {
            EconomyRibbon(economy)
        }

        // Market Status Hero Card
        item {
            MarketHeroCard(economy)
        }

        // Core Financial Index Canvas Sparkline
        item {
            SparklineCard(economy)
        }

        // Quick Navigation to Tools Grid
        item {
            QuickToolsGrid(onNavigateToSection)
        }

        // Top Performers section
        item {
            TopFundsCard(funds)
        }

        // Market News section
        item {
            NewsSection(marketNews)
        }
    }
}

// --- Economy Indicators Horizontal Scroll ---
@Composable
fun EconomyRibbon(economy: EconomyUpdate) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                RibbonItem(
                    title = "Gold / Tola",
                    value = "Rs. ${String.format("%,.0f", economy.goldRateTolaPKR)}",
                    change = economy.goldChange,
                    isPositive = economy.goldChange >= 0
                )
            }
            item {
                RibbonItem(
                    title = "USD / PKR",
                    value = "Rs. ${String.format("%.2f", economy.usdToPkr)}",
                    change = economy.usdChange,
                    isPositive = economy.usdChange <= 0 // Lower USD rate is positive for Pakistan economy
                )
            }
            item {
                RibbonItem(
                    title = "SBP Policy Rate",
                    value = "${economy.spPolicyRate}%",
                    change = 0.0,
                    isNeutral = true
                )
            }
            item {
                RibbonItem(
                    title = "Inflation (CPI)",
                    value = "${economy.inflationRate}%",
                    change = -0.45,
                    isPositive = true // Negative inflation change (easing) is positive
                )
            }
        }
    }
}

@Composable
fun RibbonItem(
    title: String,
    value: String,
    change: Double,
    isPositive: Boolean = true,
    isNeutral: Boolean = false
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(LightSlate)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Column {
            Text(title, fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(value, fontSize = 13.sp, color = NavyPrimary, fontWeight = FontWeight.Bold)
                if (!isNeutral) {
                    val color = if (isPositive) JadeGreen else Color.Red
                    val arrow = if (isPositive) "▲" else "▼"
                    Text(
                        text = "$arrow ${String.format("%.2f", change)}%",
                        color = color,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// --- Market Status Card ---
@Composable
fun MarketHeroCard(economy: EconomyUpdate) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = NavyPrimary),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "KSE-100 PSX INDEX",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (economy.isMarketOpen) JadeGreen.copy(alpha = 0.2f) else Color.Red.copy(alpha = 0.2f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(if (economy.isMarketOpen) JadeGreen else Color.Red)
                        )
                        Text(
                            text = if (economy.isMarketOpen) "MARKET OPEN" else "MARKET CLOSED",
                            color = if (economy.isMarketOpen) JadeGreen else Color.Red,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${String.format("%,.2f", economy.kse100Index)} pts",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val arrow = if (economy.kse100Change >= 0) "▲" else "▼"
                val tint = if (economy.kse100Change >= 0) JadeGreen else Color.Red
                Text(
                    text = "$arrow ${String.format("%.2f", economy.kse100Change)}%",
                    color = tint,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = "Today's PSX Activity",
                    color = Color.White.copy(alpha = 0.5f),
                    fontSize = 12.sp
                )
            }
        }
    }
}

// --- Live Market Chart Canvas Sparkline ---
@Composable
fun SparklineCard(economy: EconomyUpdate) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "KSE-100 Performance Wave",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = NavyPrimary
            )
            Text(
                "Simulated intraday live ticker feed",
                fontSize = 11.sp,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // Sparkline Line Drawer
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val linePath = Path()
                    val width = size.width
                    val height = size.height

                    // Simple mock coordinates representing recent market fluctuations
                    val points = listOf(
                        0.05f to 0.70f,
                        0.15f to 0.50f,
                        0.25f to 0.65f,
                        0.35f to 0.40f,
                        0.48f to 0.55f,
                        0.60f to 0.30f,
                        0.75f to 0.38f,
                        0.88f to 0.15f,
                        1.00f to if (economy.kse100Change >= 0) 0.10f else 0.45f
                    )

                    linePath.moveTo(points[0].first * width, points[0].second * height)
                    for (i in 1 until points.size) {
                        linePath.lineTo(points[i].first * width, points[i].second * height)
                    }

                    drawPath(
                        path = linePath,
                        color = if (economy.kse100Change >= 0) JadeGreen else Color.Red,
                        style = Stroke(width = 3.dp.toPx())
                    )
                }
            }
        }
    }
}

// --- Quick Navigation to Sub sections ---
@Composable
fun QuickToolsGrid(onNavigateToSection: (String) -> Unit) {
    Column {
        Text(
            text = "INVESTMENT PORTALS",
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            color = NavyPrimary,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            PortalItem(
                title = "Calculators",
                icon = Icons.Default.Calculate,
                color = JadeGreen,
                modifier = Modifier.weight(1f),
                onClick = { onNavigateToSection("calculators") }
            )
            PortalItem(
                title = "AMCs",
                icon = Icons.Default.CorporateFare,
                color = GoldAccent,
                modifier = Modifier.weight(1f),
                onClick = { onNavigateToSection("amcs") }
            )
            PortalItem(
                title = "Watchlist",
                icon = Icons.Default.Star,
                color = ConventionalBlue,
                modifier = Modifier.weight(1f),
                onClick = { onNavigateToSection("watchlist") }
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            PortalItem(
                title = "Price Alerts",
                icon = Icons.Default.AddAlert,
                color = Color.Red,
                modifier = Modifier.weight(1f),
                onClick = { onNavigateToSection("alerts") }
            )
            PortalItem(
                title = "Profile Settings",
                icon = Icons.Default.Settings,
                color = NavyPrimary,
                modifier = Modifier.weight(1f),
                onClick = { onNavigateToSection("settings") }
            )
        }
    }
}

@Composable
fun PortalItem(
    title: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = modifier.clickable { onClick() },
        elevation = CardDefaults.cardElevation(2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = title, tint = color)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = NavyPrimary)
        }
    }
}

// --- Top Funds Performing Card ---
@Composable
fun TopFundsCard(funds: List<MutualFund>) {
    val topFunds = remember(funds) {
        funds.sortedByDescending { it.return1Y }.take(3)
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "Top Mutual Funds (1Y Return)",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = NavyPrimary
            )
            Spacer(modifier = Modifier.height(12.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                topFunds.forEach { fund ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(LightSlate)
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(if (fund.isShariah) JadeGreen else ConventionalBlue)
                                        .padding(horizontal = 4.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = if (fund.isShariah) "S" else "C",
                                        color = Color.White,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                                Text(fund.symbol, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NavyPrimary)
                            }
                            Text(fund.name, fontSize = 11.sp, color = Color.Gray)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("+${String.format("%.2f", fund.return1Y)}%", color = JadeGreen, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                            Text("1-Year Yield", fontSize = 9.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

// --- News Section ---
@Composable
fun NewsSection(news: List<MarketNews>) {
    Column {
        Text(
            text = "MUTUAL FUNDS & PSX UPDATES",
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            color = NavyPrimary,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            news.forEach { item ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(NavyPrimary.copy(alpha = 0.1f))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(item.category, color = NavyPrimary, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                            Text(
                                text = SimpleDateFormat("h:mm a, d MMM", Locale.getDefault()).format(Date(item.timestamp)),
                                fontSize = 10.sp,
                                color = Color.Gray
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(item.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NavyPrimary)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(item.snippet, fontSize = 11.sp, color = Color.Gray, lineHeight = 16.sp)
                    }
                }
            }
        }
    }
}

// --- Mutual Funds Catalog Tab ---
@Composable
fun MutualFundsTab(viewModel: AuraViewModel) {
    val search by viewModel.fundSearchQuery.collectAsStateWithLifecycle()
    val shariahFilter by viewModel.fundShariahFilter.collectAsStateWithLifecycle()
    val categoryFilter by viewModel.fundCategoryFilter.collectAsStateWithLifecycle()
    val sortOption by viewModel.fundSortOption.collectAsStateWithLifecycle()
    val funds by viewModel.funds.collectAsStateWithLifecycle()

    var selectedFundDetail by remember { mutableStateOf<MutualFund?>(null) }

    val filteredFunds = remember(funds, search, shariahFilter, categoryFilter, sortOption) {
        var res = funds.filter {
            it.name.contains(search, ignoreCase = true) || it.symbol.contains(search, ignoreCase = true)
        }
        if (shariahFilter == "Shariah") {
            res = res.filter { it.isShariah }
        } else if (shariahFilter == "Conventional") {
            res = res.filter { !it.isShariah }
        }

        if (categoryFilter != "All") {
            res = res.filter { it.category == categoryFilter }
        }

        when (sortOption) {
            "1Y Return" -> res.sortedByDescending { it.return1Y }
            "Daily Return" -> res.sortedByDescending { it.return1D }
            "Fund Size" -> res.sortedByDescending { it.fundSizeBillion }
            "Expense Ratio" -> res.sortedBy { it.expenseRatioPercent }
            else -> res
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Mutual Funds Portal", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = NavyPrimary)
            Text("Search, filter, and buy certified MUFAP funds in Pakistan.", fontSize = 12.sp, color = Color.Gray)
        }

        // Search Bar & Filters
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    // Outlined search
                    OutlinedTextField(
                        value = search,
                        onValueChange = { viewModel.fundSearchQuery.value = it },
                        placeholder = { Text("Search funds (e.g. Meezan, NBP)...", fontSize = 13.sp) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    // Shariah Filter Toggle
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("All", "Shariah", "Conventional").forEach { option ->
                            val active = shariahFilter == option
                            val chipBg = if (active) (if (option == "Shariah") JadeGreen else ConventionalBlue) else LightSlate
                            val chipText = if (active) Color.White else NavyPrimary

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(chipBg)
                                    .clickable { viewModel.fundShariahFilter.value = option }
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(option, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = chipText)
                            }
                        }
                    }

                    // Category Select Horizontal List
                    Text("Category:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(listOf("All", "Equity", "Income", "Money Market", "Balanced")) { cat ->
                            val active = categoryFilter == cat
                            FilterChip(
                                selected = active,
                                onClick = { viewModel.fundCategoryFilter.value = cat },
                                label = { Text(cat, fontSize = 11.sp) }
                            )
                        }
                    }

                    // Sorting selector row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Sort by:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("1Y Return", "Daily Return", "Fund Size", "Expense Ratio").forEach { opt ->
                                val active = sortOption == opt
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(if (active) NavyPrimary else LightSlate)
                                        .clickable { viewModel.fundSortOption.value = opt }
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(opt, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = if (active) Color.White else NavyPrimary)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Fund List Items
        items(filteredFunds) { fund ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { selectedFundDetail = fund },
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(if (fund.isShariah) JadeGreen else ConventionalBlue)
                                    .padding(horizontal = 4.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = if (fund.isShariah) "SHARIAH" else "CONV",
                                    color = Color.White,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(fund.symbol, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
                        }
                        Text(fund.name, fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(top = 2.dp))
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("NAV: Rs. ${String.format("%.2f", fund.nav)}", fontSize = 11.sp, color = NavyPrimary, fontWeight = FontWeight.Bold)
                            Text("Risk: ${fund.riskLevel}", fontSize = 11.sp, color = if (fund.riskLevel == "High") Color.Red else (if (fund.riskLevel == "Moderate") GoldAccent else JadeGreen), fontWeight = FontWeight.Bold)
                        }
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        val isPositive = fund.return1D >= 0
                        val color = if (isPositive) JadeGreen else Color.Red
                        val sign = if (isPositive) "+" else ""
                        Text("$sign${String.format("%.2f", fund.return1D)}%", color = color, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                        Text("Daily", fontSize = 9.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("+${String.format("%.2f", fund.return1Y)}%", color = JadeGreen, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Text("1-Yr Yield", fontSize = 8.sp, color = Color.Gray)
                    }
                }
            }
        }
    }

    // Detail Dialog Sheet for Selected Fund
    if (selectedFundDetail != null) {
        FundDetailDialog(
            fund = selectedFundDetail!!,
            viewModel = viewModel,
            onDismiss = { selectedFundDetail = null }
        )
    }
}

@Composable
fun FundDetailDialog(
    fund: MutualFund,
    viewModel: AuraViewModel,
    onDismiss: () -> Unit
) {
    var showBuyForm by remember { mutableStateOf(false) }
    var buyUnits by remember { mutableStateOf("") }
    var sellUnits by remember { mutableStateOf("") }
    var remarksText by remember { mutableStateOf("") }
    var showSellForm by remember { mutableStateOf(false) }

    val context = LocalContext.current

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(if (fund.isShariah) JadeGreen else ConventionalBlue)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(if (fund.isShariah) "SHARIAH COMPLIANT" else "CONVENTIONAL", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(fund.symbol, fontWeight = FontWeight.ExtraBold, color = NavyPrimary)
                }
                Text(fund.name, fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Normal)
            }
        },
        text = {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                item {
                    Divider(modifier = Modifier.padding(vertical = 4.dp))
                }

                item {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Current NAV:", fontSize = 12.sp, color = Color.Gray)
                        Text("Rs. ${String.format("%.2f", fund.nav)}", fontWeight = FontWeight.Bold, color = NavyPrimary)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Fund Size:", fontSize = 12.sp, color = Color.Gray)
                        Text("Rs. ${fund.fundSizeBillion} Billion", fontWeight = FontWeight.Bold, color = NavyPrimary)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Expense Ratio:", fontSize = 12.sp, color = Color.Gray)
                        Text("${fund.expenseRatioPercent}%", fontWeight = FontWeight.Bold, color = NavyPrimary)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Benchmark:", fontSize = 12.sp, color = Color.Gray)
                        Text(fund.benchmark, fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 11.sp)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Fund Manager:", fontSize = 12.sp, color = Color.Gray)
                        Text(fund.fundManager, fontWeight = FontWeight.Bold, color = NavyPrimary)
                    }
                }

                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = LightSlate),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text("HISTORICAL PERFORMANCE", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = NavyPrimary)
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("1-Month:", fontSize = 11.sp)
                                Text("+${fund.return1M}%", color = JadeGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("6-Month:", fontSize = 11.sp)
                                Text("+${fund.return6M}%", color = JadeGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("1-Year Yield:", fontSize = 11.sp)
                                Text("+${fund.return1Y}%", color = JadeGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("3-Year Yield:", fontSize = 11.sp)
                                Text("+${fund.return3Y}%", color = JadeGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Since Inception:", fontSize = 11.sp)
                                Text("+${fund.returnInception}%", color = JadeGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            }
                        }
                    }
                }

                if (showBuyForm) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
                            Text("Log Purchase Record", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary)
                            OutlinedTextField(
                                value = buyUnits,
                                onValueChange = { buyUnits = it },
                                label = { Text("Units to Buy") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                            val estCost = buyUnits.toDoubleOrNull()?.let { it * fund.nav } ?: 0.0
                            if (estCost > 0) {
                                Text("Est. Investment Cost: Rs. ${String.format("%,.2f", estCost)}", color = JadeGreen, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                            OutlinedTextField(
                                value = remarksText,
                                onValueChange = { remarksText = it },
                                label = { Text("Remarks (optional)") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                            Button(
                                onClick = {
                                    val u = buyUnits.toDoubleOrNull()
                                    if (u != null && u > 0) {
                                        viewModel.addBuyRecord(fund.symbol, u, fund.nav, remarksText)
                                        Toast.makeText(context, "Logged purchase for ${fund.symbol}", Toast.LENGTH_SHORT).show()
                                        onDismiss()
                                    } else {
                                        Toast.makeText(context, "Enter a valid unit amount", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Confirm Portfolio Buy")
                            }
                        }
                    }
                }

                if (showSellForm) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 10.dp)) {
                            Text("Log Redemption Record", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary)
                            OutlinedTextField(
                                value = sellUnits,
                                onValueChange = { sellUnits = it },
                                label = { Text("Units to Sell/Redeem") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                            val estRedeemVal = sellUnits.toDoubleOrNull()?.let { it * fund.nav } ?: 0.0
                            if (estRedeemVal > 0) {
                                Text("Est. Redemption Cashout: Rs. ${String.format("%,.2f", estRedeemVal)}", color = Color.Red, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                            OutlinedTextField(
                                value = remarksText,
                                onValueChange = { remarksText = it },
                                label = { Text("Remarks (optional)") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )
                            Button(
                                onClick = {
                                    val u = sellUnits.toDoubleOrNull()
                                    if (u != null && u > 0) {
                                        viewModel.addSellRecord(fund.symbol, u, fund.nav, remarksText)
                                        Toast.makeText(context, "Logged redemption for ${fund.symbol}", Toast.LENGTH_SHORT).show()
                                        onDismiss()
                                    } else {
                                        Toast.makeText(context, "Enter valid units", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Confirm Portfolio Sell")
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            if (!showBuyForm && !showSellForm) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { showBuyForm = true },
                        colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Buy / Invest")
                    }
                    Button(
                        onClick = { showSellForm = true },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Redeem / Sell")
                    }
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Dismiss", color = NavyPrimary)
            }
        }
    )
}

// --- Portfolio Tab ---
@Composable
fun PortfolioTab(viewModel: AuraViewModel) {
    val metrics by viewModel.portfolioMetrics.collectAsStateWithLifecycle()
    val transactions by viewModel.transactions.collectAsStateWithLifecycle()
    val sipPlans by viewModel.sipPlans.collectAsStateWithLifecycle()
    val currentPortfolioId by viewModel.selectedPortfolioId.collectAsStateWithLifecycle()
    val availablePortfolios by viewModel.availablePortfolios.collectAsStateWithLifecycle()
    val funds by viewModel.funds.collectAsStateWithLifecycle()

    var showAddPortfolioForm by remember { mutableStateOf(false) }
    var newPortfolioName by remember { mutableStateOf("") }

    var selectedTimeRange by remember { mutableStateOf("1Y") } // "1M", "3M", "1Y", "ALL"
    var zoomLevel by remember { mutableStateOf(1.0f) } // 1.0x to 3.0x zoom
    var panOffset by remember { mutableStateOf(0.0f) } // -1.0 to 1.0 pan
    var crosshairIndex by remember { mutableStateOf(-1) }

    // SIP scheduling states
    var selectedSipFund by remember { mutableStateOf("") }
    var sipAmount by remember { mutableStateOf("10000") }
    var sipFrequency by remember { mutableStateOf("Monthly") }
    var showSipScheduler by remember { mutableStateOf(false) }

    // Report active tabs
    var activeReportTab by remember { mutableStateOf("tax") } // "tax", "zakat", "rebalance"
    var isTaxFiler by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Multi-Portfolio Selector Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Multi-Portfolio Vault", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = NavyPrimary)
                    Text("Consolidate asset pools, tax compliance, and automated SIPs.", fontSize = 11.sp, color = Color.Gray)
                }
                IconButton(onClick = { showAddPortfolioForm = !showAddPortfolioForm }) {
                    Icon(
                        imageVector = Icons.Default.AddCircle,
                        contentDescription = "Create Custom Portfolio",
                        tint = JadeGreen,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }

        // Inline Add Portfolio Form
        if (showAddPortfolioForm) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Establish New Asset Portfolio", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NavyPrimary)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = newPortfolioName,
                                onValueChange = { newPortfolioName = it },
                                label = { Text("Portfolio Label (e.g. Retirement)") },
                                modifier = Modifier.weight(1f),
                                singleLine = true
                            )
                            Button(
                                onClick = {
                                    if (newPortfolioName.isNotBlank()) {
                                        viewModel.addNewPortfolio(newPortfolioName)
                                        newPortfolioName = ""
                                        showAddPortfolioForm = false
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = JadeGreen)
                            ) {
                                Text("Add")
                            }
                        }
                    }
                }
            }
        }

        // Scrollable Portfolio Tabs Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                availablePortfolios.forEach { portId ->
                    FilterChip(
                        selected = currentPortfolioId == portId,
                        onClick = { viewModel.selectedPortfolioId.value = portId },
                        label = { Text(portId, fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NavyPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }

        // Consolidated Portfolio Gold/Navy Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = NavyDark),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("$currentPortfolioId PORTFOLIO VALUE", color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Text("Rs. ${String.format("%,.2f", metrics.currentValue)}", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("Total Capital Invested", color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp)
                            Text("Rs. ${String.format("%,.2f", metrics.totalInvested)}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Unrealized Yield", color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp)
                            val arrow = if (metrics.totalProfitLoss >= 0) "▲" else "▼"
                            val tint = if (metrics.totalProfitLoss >= 0) JadeGreen else Color.Red
                            Text(
                                text = "$arrow Rs. ${String.format("%,.2f", metrics.totalProfitLoss)} (${String.format("%.2f", metrics.profitLossPercent)}%)",
                                color = tint,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color.White.copy(alpha = 0.1f))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Default.TrendingUp, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(16.dp))
                            Text("CAGR: ${String.format("%.1f", metrics.cagrPercent)}%", color = GoldAccent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Default.Speed, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(16.dp))
                            Text("XIRR Estimate: ${String.format("%.1f", metrics.xirrPercent)}%", color = GoldAccent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // Premium Interactive Line Chart Panel with Zoom/Pan & Touch Crosshair
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Interactive Valuation Trend", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
                            Text("Drag chart or slide below to zoom and analyze historic trend.", fontSize = 10.sp, color = Color.Gray)
                        }
                        // Timeframe chips
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            listOf("1M", "3M", "1Y", "ALL").forEach { range ->
                                FilterChip(
                                    selected = selectedTimeRange == range,
                                    onClick = { selectedTimeRange = range },
                                    label = { Text(range, fontSize = 9.sp) },
                                    modifier = Modifier.height(28.dp)
                                )
                            }
                        }
                    }

                    // Simulated Historic Data Generation based on total value
                    val pointsCount = when (selectedTimeRange) {
                        "1M" -> 30
                        "3M" -> 90
                        "1Y" -> 365
                        else -> 500
                    }
                    val baseValue = metrics.totalInvested.coerceAtLeast(100000.0)
                    val currentValue = metrics.currentValue.coerceAtLeast(baseValue)
                    val trendPoints = remember(metrics, selectedTimeRange, pointsCount) {
                        val list = mutableListOf<Double>()
                        for (i in 0 until pointsCount) {
                            val progress = i.toDouble() / (pointsCount - 1)
                            // build smooth curve from base to current with slight market noise
                            val noise = (progress * progress * progress) * (currentValue - baseValue) + baseValue
                            val randomNoise = Math.sin(progress * 15.0) * (baseValue * 0.05) + Math.cos(progress * 50.0) * (baseValue * 0.02)
                            list.add((noise + randomNoise).coerceAtLeast(50000.0))
                        }
                        list
                    }

                    // Render Custom Canvas with Zoom and Pan applying
                    val zoomedPoints = remember(trendPoints, zoomLevel, panOffset) {
                        val sliceSize = (trendPoints.size / zoomLevel).toInt().coerceIn(10, trendPoints.size)
                        val maxStart = trendPoints.size - sliceSize
                        val normalizedPan = (panOffset + 1.0f) / 2.0f // 0.0 to 1.0
                        val startIndex = (normalizedPan * maxStart).toInt().coerceIn(0, maxStart)
                        trendPoints.subList(startIndex, startIndex + sliceSize)
                    }

                    val maxPointVal = zoomedPoints.maxOrNull() ?: 1.0
                    val minPointVal = zoomedPoints.minOrNull() ?: 0.0
                    val rangeVal = (maxPointVal - minPointVal).coerceAtLeast(1.0)

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .background(LightSlate.copy(alpha = 0.5f))
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height
                            val spacing = w / (zoomedPoints.size - 1).coerceAtLeast(1)

                            // 1. Draw horizontal benchmark lines
                            for (p in 1..3) {
                                val yBenchmark = h * (p * 0.25f)
                                drawLine(
                                    color = Color.LightGray.copy(alpha = 0.4f),
                                    start = androidx.compose.ui.geometry.Offset(0f, yBenchmark),
                                    end = androidx.compose.ui.geometry.Offset(w, yBenchmark),
                                    strokeWidth = 1.dp.toPx()
                                )
                            }

                            // 2. Draw continuous line path
                            val path = androidx.compose.ui.graphics.Path()
                            val fillPath = androidx.compose.ui.graphics.Path()

                            var lastX = 0f
                            var lastY = h

                            zoomedPoints.forEachIndexed { index, value ->
                                val x = index * spacing
                                val ratio = (value - minPointVal) / rangeVal
                                val y = h - (ratio * h * 0.85f).toFloat() - (h * 0.07f).toFloat()

                                if (index == 0) {
                                    path.moveTo(x, y)
                                    fillPath.moveTo(x, h)
                                    fillPath.lineTo(x, y)
                                } else {
                                    path.lineTo(x, y)
                                    fillPath.lineTo(x, y)
                                }
                                if (index == zoomedPoints.size - 1) {
                                    fillPath.lineTo(x, h)
                                }
                                lastX = x
                                lastY = y
                            }

                            // Fill translucent glow under path
                            drawPath(
                                path = fillPath,
                                brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                                    colors = listOf(JadeGreen.copy(alpha = 0.25f), Color.Transparent)
                                )
                            )

                            // Main glowing line
                            drawPath(
                                path = path,
                                color = JadeGreen,
                                style = Stroke(width = 2.5.dp.toPx(), join = androidx.compose.ui.graphics.StrokeJoin.Round)
                            )

                            // Crosshair slider tracking indicator
                            if (crosshairIndex in 0 until zoomedPoints.size) {
                                val xCross = crosshairIndex * spacing
                                val ratioCross = (zoomedPoints[crosshairIndex] - minPointVal) / rangeVal
                                val yCross = h - (ratioCross * h * 0.85f).toFloat() - (h * 0.07f).toFloat()

                                drawLine(
                                    color = NavyPrimary.copy(alpha = 0.4f),
                                    start = androidx.compose.ui.geometry.Offset(xCross, 0f),
                                    end = androidx.compose.ui.geometry.Offset(xCross, h),
                                    strokeWidth = 1.dp.toPx()
                                )

                                drawCircle(
                                    color = NavyPrimary,
                                    radius = 6.dp.toPx(),
                                    center = androidx.compose.ui.geometry.Offset(xCross, yCross)
                                )
                                drawCircle(
                                    color = Color.White,
                                    radius = 3.dp.toPx(),
                                    center = androidx.compose.ui.geometry.Offset(xCross, yCross)
                                )
                            }
                        }
                    }

                    // Dynamic Crosshair Label
                    if (crosshairIndex in 0 until zoomedPoints.size) {
                        val hoveredVal = zoomedPoints[crosshairIndex]
                        Row(
                            modifier = Modifier.fillMaxWidth().background(NavyPrimary.copy(alpha = 0.05f)).padding(6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Crosshair Valuation:", fontSize = 11.sp, color = NavyPrimary, fontWeight = FontWeight.Bold)
                            Text("Rs. ${String.format("%,.2f", hoveredVal)}", fontSize = 11.sp, color = JadeGreen, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Interactive Gestures/Slider Controller for zooming/panning
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Crosshair Search Pointer", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NavyPrimary)
                            Slider(
                                value = if (crosshairIndex < 0) 0f else crosshairIndex.toFloat(),
                                onValueChange = { crosshairIndex = it.toInt() },
                                valueRange = 0f..zoomedPoints.size.minus(1).toFloat().coerceAtLeast(1f),
                                modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                            )
                            IconButton(onClick = { crosshairIndex = -1 }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear Pin", modifier = Modifier.size(16.dp))
                            }
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            // Zoom controls
                            Button(
                                onClick = { zoomLevel = (zoomLevel + 0.5f).coerceAtMost(3.0f) },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary.copy(alpha = 0.08f), contentColor = NavyPrimary)
                            ) {
                                Text("Zoom In (${String.format("%.1f", zoomLevel)}x)", fontSize = 10.sp)
                            }
                            Button(
                                onClick = { zoomLevel = (zoomLevel - 0.5f).coerceAtLeast(1.0f) },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary.copy(alpha = 0.08f), contentColor = NavyPrimary)
                            ) {
                                Text("Zoom Out", fontSize = 10.sp)
                            }
                            Button(
                                onClick = { panOffset = if (panOffset < 0f) 0.5f else -0.5f },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary.copy(alpha = 0.08f), contentColor = NavyPrimary)
                            ) {
                                Text("Pan Left/Right", fontSize = 10.sp)
                            }
                        }
                    }
                }
            }
        }

        // Custom Asset Allocation Pie/Donut Chart Component
        if (metrics.assetAllocation.isNotEmpty()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Dynamic Asset Allocation Ratio", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            Box(
                                modifier = Modifier.size(100.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    var currentAngle = 0f
                                    val totalVal = metrics.assetAllocation.values.sum()
                                    val colors = listOf(JadeGreen, GoldAccent, ConventionalBlue, Color.Red)
                                    var idx = 0

                                    if (totalVal > 0) {
                                        for ((type, pct) in metrics.assetAllocation) {
                                            val sweepAngle = (pct / 100.0 * 360.0).toFloat()
                                            drawArc(
                                                color = colors[idx % colors.size],
                                                startAngle = currentAngle,
                                                sweepAngle = sweepAngle,
                                                useCenter = false,
                                                style = Stroke(width = 18.dp.toPx())
                                            )
                                            currentAngle += sweepAngle
                                            idx++
                                        }
                                    }
                                }
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.weight(1f)) {
                                val colors = listOf(JadeGreen, GoldAccent, ConventionalBlue, Color.Red)
                                var idx = 0
                                for ((type, pct) in metrics.assetAllocation) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(colors[idx % colors.size]))
                                        Text("$type: ${String.format("%.1f", pct)}%", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = NavyPrimary)
                                    }
                                    idx++
                                }
                            }
                        }
                    }
                }
            }
        }

        // Active Holdings List
        if (metrics.holdingDetails.isEmpty()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(Icons.Default.TrendingUp, contentDescription = null, tint = JadeGreen.copy(alpha = 0.5f), modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("No investments recorded in $currentPortfolioId.", fontSize = 14.sp, color = Color.Gray, textAlign = TextAlign.Center)
                        Text("Browse the 'Funds' tab to make simulated purchases into this portfolio.", fontSize = 11.sp, color = Color.Gray, textAlign = TextAlign.Center)
                    }
                }
            }
        } else {
            item {
                Text("CURRENT PORTFOLIO ASSETS", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary, letterSpacing = 1.sp)
            }

            items(metrics.holdingDetails) { holding ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text(holding.symbol, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
                                Text("${String.format("%.4f", holding.units)} Units", fontSize = 11.sp, color = Color.Gray)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("Rs. ${String.format("%,.2f", holding.currentValue)}", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
                                val color = if (holding.profitLoss >= 0) JadeGreen else Color.Red
                                val sign = if (holding.profitLoss >= 0) "+" else ""
                                Text("$sign${String.format("%.2f", holding.profitLossPercent)}%", color = color, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }

        // Automated SIP Scheduler Panel (WorkManager integration simulated)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Systematic Investment (SIP) Scheduler", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
                            Text("Establish automated weekly/monthly savings routines.", fontSize = 10.sp, color = Color.Gray)
                        }
                        IconButton(onClick = { showSipScheduler = !showSipScheduler }) {
                            Icon(
                                imageVector = if (showSipScheduler) Icons.Default.Close else Icons.Default.AddCircle,
                                contentDescription = "Sip Action",
                                tint = JadeGreen
                            )
                        }
                    }

                    if (showSipScheduler) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Schedule Automated Investment Plan", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary)

                            OutlinedTextField(
                                value = selectedSipFund,
                                onValueChange = { selectedSipFund = it },
                                label = { Text("Fund Symbol (e.g. MEEZAN-MIF)") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true
                            )

                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = sipAmount,
                                    onValueChange = { sipAmount = it },
                                    label = { Text("Periodic Amount (Rs.)") },
                                    modifier = Modifier.weight(1f),
                                    singleLine = true
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Frequency", fontSize = 10.sp, color = Color.Gray)
                                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        listOf("Weekly", "Monthly").forEach { freq ->
                                            FilterChip(
                                                selected = sipFrequency == freq,
                                                onClick = { sipFrequency = freq },
                                                label = { Text(freq, fontSize = 10.sp) }
                                            )
                                        }
                                    }
                                }
                            }

                            Button(
                                onClick = {
                                    if (selectedSipFund.isNotBlank()) {
                                        val amt = sipAmount.toDoubleOrNull() ?: 10000.0
                                        viewModel.createSipPlan(selectedSipFund, sipFrequency, amt, currentPortfolioId)
                                        selectedSipFund = ""
                                        showSipScheduler = false
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Activate Automatic SIP Routine")
                            }
                        }
                    }

                    // Display active SIP schedules for current portfolio
                    val portfolioSips = sipPlans.filter { it.portfolioId == currentPortfolioId }
                    if (portfolioSips.isNotEmpty()) {
                        Text("Active Automatic Schedules:", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary)
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            portfolioSips.forEach { sip ->
                                Row(
                                    modifier = Modifier.fillMaxWidth().background(LightSlate).padding(10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(sip.name, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary)
                                        Text("${sip.frequency} automated deposit of Rs. ${String.format("%,.2f", sip.amount)}", fontSize = 10.sp, color = Color.Gray)
                                    }
                                    IconButton(onClick = { viewModel.cancelSipPlan(sip.id) }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Cancel", tint = Color.Red, modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Compliance Report Tools: Tax, Zakat and Robo-Rebalancer suggestions
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Tax, Zakat & Robo-Adviser Reports", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)

                    // Tab selector row
                    Row(
                        modifier = Modifier.fillMaxWidth().background(LightSlate).padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        listOf("tax" to "Tax Estimator", "zakat" to "Zakat Calculator", "rebalance" to "Robo Advisor").forEach { (tab, label) ->
                            Button(
                                onClick = { activeReportTab = tab },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (activeReportTab == tab) NavyPrimary else Color.Transparent,
                                    contentColor = if (activeReportTab == tab) Color.White else NavyPrimary
                                ),
                                modifier = Modifier.weight(1f),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text(label, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    when (activeReportTab) {
                        "tax" -> {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("FBR Pakistan Tax Status", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("Filer", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                        Switch(checked = isTaxFiler, onCheckedChange = { isTaxFiler = it })
                                        Text("Non-Filer", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                                Text("In accordance with Pakistan's Income Tax Ordinance, capital gains tax is computed based on holding periods:", fontSize = 11.sp, color = Color.Gray)

                                val taxRate = if (isTaxFiler) 0.15 else 0.30
                                val estimatedGain = (metrics.totalProfitLoss).coerceAtLeast(0.0)
                                val computedTax = estimatedGain * taxRate

                                Row(modifier = Modifier.fillMaxWidth().background(LightSlate).padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("Unrealized Capital Gains:", fontSize = 12.sp)
                                    Text("Rs. ${String.format("%,.2f", estimatedGain)}", fontWeight = FontWeight.Bold)
                                }
                                Row(modifier = Modifier.fillMaxWidth().background(LightSlate).padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("Applicable Tax Rate:", fontSize = 12.sp)
                                    Text("${String.format("%.1f", taxRate * 100)}%", fontWeight = FontWeight.Bold)
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth().background(JadeGreen.copy(alpha = 0.1f)).padding(10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Estimated Capital Gains Tax:", fontSize = 12.sp, color = JadeGreen, fontWeight = FontWeight.Bold)
                                    Text("Rs. ${String.format("%,.2f", computedTax)}", color = JadeGreen, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        "zakat" -> {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Zakat on debt/income mutual funds in Pakistan is deducted at source at 2.5% under the Zakat & Ushr Act.", fontSize = 11.sp, color = Color.Gray)

                                // Group savings mutual funds
                                val savingAssetsVal = metrics.holdingDetails
                                    .filter { it.category == "Income" || it.category == "Money Market" || it.category == "Balanced" }
                                    .sumOf { it.currentValue }

                                val computedZakat = savingAssetsVal * 0.025

                                Row(modifier = Modifier.fillMaxWidth().background(LightSlate).padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("Eligible Savings NAV Assets:", fontSize = 12.sp)
                                    Text("Rs. ${String.format("%,.2f", savingAssetsVal)}", fontWeight = FontWeight.Bold)
                                }
                                Row(modifier = Modifier.fillMaxWidth().background(LightSlate).padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("Deduction Rate:", fontSize = 12.sp)
                                    Text("2.5%", fontWeight = FontWeight.Bold)
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth().background(GoldAccent.copy(alpha = 0.1f)).padding(10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Source Zakat Computation:", fontSize = 12.sp, color = NavyPrimary, fontWeight = FontWeight.Bold)
                                    Text("Rs. ${String.format("%,.2f", computedZakat)}", color = NavyPrimary, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        "rebalance" -> {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("AI Robo-Adviser Asset Allocation Suggestion:", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary)

                                val equityAllocation = metrics.assetAllocation["Mutual Fund"] ?: 0.0
                                val stockAllocation = metrics.assetAllocation["Stock"] ?: 0.0
                                val totalRiskAssets = equityAllocation + stockAllocation

                                val guidance = if (totalRiskAssets > 70.0) {
                                    "🚨 RISK ALERT: High exposure to volatile equity/assets. Consider reallocating 20% to low-risk Money Market funds to lock in yields."
                                } else if (totalRiskAssets < 30.0) {
                                    "📈 INVESTMENT SIGNAL: Conservative portfolio. Consider shifting 15% to high-yield Equity mutual funds to combat PKR inflation."
                                } else {
                                    "✅ OPTIMIZED ALLOCATION: Your portfolio risk allocation meets standard diversification criteria."
                                }

                                Card(
                                    colors = CardDefaults.cardColors(containerColor = LightSlate),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = guidance,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = NavyPrimary,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Export Statement Excel/Sheets & Reset Operations
        if (metrics.holdingDetails.isNotEmpty()) {
            item {
                val context = androidx.compose.ui.platform.LocalContext.current
                Button(
                    onClick = {
                        val csvData = viewModel.exportPortfolioToCsv()
                        val shareIntent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                            type = "text/csv"
                            putExtra(android.content.Intent.EXTRA_SUBJECT, "$currentPortfolioId Portfolio Statement")
                            putExtra(android.content.Intent.EXTRA_TEXT, csvData)
                        }
                        context.startActivity(android.content.Intent.createChooser(shareIntent, "Export Investment Statement"))
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary, contentColor = Color.White),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Export Statement (Excel / CSV)", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(4.dp))
            }

            item {
                Button(
                    onClick = { viewModel.resetPortfolio() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.1f), contentColor = Color.Red),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Clear Simulated Holdings")
                }
            }
        }
    }
}

// --- AI Assistant Tab ---
@Composable
fun AiAssistantTab(viewModel: AuraViewModel) {
    val activeAdvisor by viewModel.activeAdvisor.collectAsStateWithLifecycle()
    val aiResponse by viewModel.aiResponse.collectAsStateWithLifecycle()
    val aiLoading by viewModel.aiLoading.collectAsStateWithLifecycle()
    val aiError by viewModel.aiError.collectAsStateWithLifecycle()

    var chatInput by remember { mutableStateOf("") }

    val advisors = listOf(
        Quadruple("advisor", "Investment Advisor", "Compounding & long-term savings assistant", Icons.Default.SupervisedUserCircle),
        Quadruple("expert", "Fund Expert", "MUFAP parameters & fund mechanics guide", Icons.Default.TrendingUp),
        Quadruple("shariah", "Shariah Guide", "Halal investments & purification criteria", Icons.Default.AllInclusive),
        Quadruple("analyst", "Market Analyst", "Macro-economics & SBP decision analyst", Icons.Default.BarChart)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("AI Financial Companion", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = NavyPrimary)
            Text("Select a specialized advisor for smart financial inquiries.", fontSize = 12.sp, color = Color.Gray)
        }

        // Advisor Selection slider
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(advisors) { (id, name, desc, icon) ->
                    val active = activeAdvisor == id
                    val cardBg = if (active) NavyPrimary else Color.White
                    val textColor = if (active) Color.White else NavyPrimary

                    Card(
                        colors = CardDefaults.cardColors(containerColor = cardBg),
                        modifier = Modifier
                            .width(160.dp)
                            .clickable {
                                viewModel.setAdvisorPersona(id)
                                viewModel.clearAiResponse()
                            },
                        shape = RoundedCornerShape(14.dp),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Icon(imageVector = icon, contentDescription = name, tint = if (active) GoldAccent else JadeGreen, modifier = Modifier.size(24.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(name, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = textColor)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(desc, fontSize = 9.sp, color = if (active) Color.White.copy(alpha = 0.7f) else Color.Gray, lineHeight = 12.sp)
                        }
                    }
                }
            }
        }

        // Active Advisor Hero Info
        val activeAdvObj = advisors.firstOrNull { it.first == activeAdvisor }
        if (activeAdvObj != null) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = LightSlate), modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(activeAdvObj.fourth, contentDescription = null, tint = JadeGreen, modifier = Modifier.size(32.dp))
                        Column {
                            Text(activeAdvObj.second, fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 14.sp)
                            Text("Ready to answer certified inquiries for Pakistan investment structures.", fontSize = 11.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }

        // Question Input
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = chatInput,
                        onValueChange = { chatInput = it },
                        placeholder = { Text("Ask anything (e.g. What is a compounding SIP? Is Meezan Sovereign fund secure?)...", fontSize = 13.sp) },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2,
                        maxLines = 4,
                        shape = RoundedCornerShape(12.dp)
                    )

                    Button(
                        onClick = {
                            viewModel.askFinancialAi(chatInput)
                            chatInput = ""
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                        modifier = Modifier.fillMaxWidth(),
                        enabled = chatInput.isNotBlank() && !aiLoading
                    ) {
                        if (aiLoading) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = Color.White)
                                Text("Consulting advisor...")
                            }
                        } else {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                Text("Ask Advisor")
                            }
                        }
                    }
                }
            }
        }

        // Advisor Response Display
        if (aiResponse.isNotBlank() || aiError != null) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Advisor Response", fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 14.sp)
                            IconButton(onClick = { viewModel.clearAiResponse() }) {
                                Icon(Icons.Default.Close, contentDescription = "Clear", modifier = Modifier.size(16.dp))
                            }
                        }
                        Divider(modifier = Modifier.padding(vertical = 8.dp))

                        if (aiError != null) {
                            Text(aiError!!, color = Color.Red, fontSize = 12.sp)
                        } else {
                            Text(aiResponse, color = NavyPrimary, fontSize = 13.sp, lineHeight = 20.sp)
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            "AI responses are informational only and are not financial advice.",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

// Helper data class for Advisor representation
data class Quadruple<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

// --- Tools Layout (Side navigation router for simple screens) ---
@Composable
fun ToolsLayout(
    activeSection: String,
    onSectionSelect: (String) -> Unit,
    viewModel: AuraViewModel
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column {
            // Header with Dynamic Back navigation
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val isMenu = activeSection == "menu"
                IconButton(onClick = { onSectionSelect(if (isMenu) "none" else "menu") }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Go Back", tint = NavyPrimary)
                }
                Text(
                    text = when (activeSection) {
                        "menu" -> "Enterprise Investment Suite"
                        "calculators" -> "Calculators Portal"
                        "amcs" -> "AMC Directories"
                        "watchlist" -> "Personal Watchlist"
                        "alerts" -> "Price Alerts Manager"
                        "settings" -> "Account & Security Settings"
                        "documents" -> "Documents & Factsheets"
                        "dividend_calendar" -> "Dividend Distributions"
                        "audit_logs" -> "Compliance Audit Trail"
                        "admin_portal" -> "Administrator Panel"
                        else -> activeSection.replaceFirstChar { it.titlecase() }
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = NavyPrimary
                )
            }

            // Load child tools
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
            ) {
                when (activeSection) {
                    "menu" -> ToolsMenuGrid(onSectionSelect = onSectionSelect)
                    "calculators" -> CalculatorsScreen()
                    "amcs" -> AmcDirectoryScreen(viewModel)
                    "watchlist" -> WatchlistScreen(viewModel)
                    "alerts" -> AlertsScreen(viewModel)
                    "settings" -> SettingsScreen(viewModel)
                    "documents" -> DocumentsScreen(viewModel)
                    "dividend_calendar" -> DividendCalendarScreen(viewModel)
                    "audit_logs" -> AuditLogsScreen(viewModel)
                    "admin_portal" -> AdminPortalScreen(viewModel)
                }
            }
        }
    }
}

// Grid Menu displaying all nine functional parts
@Composable
fun ToolsMenuGrid(onSectionSelect: (String) -> Unit) {
    val items = listOf(
        Triple("calculators", "Calculators", Icons.Default.Calculate),
        Triple("amcs", "AMC Profiles", Icons.Default.Business),
        Triple("watchlist", "Watchlist", Icons.Default.Star),
        Triple("alerts", "Price Alerts", Icons.Default.Notifications),
        Triple("settings", "Security & Auth", Icons.Default.Settings),
        Triple("documents", "Reports & KIIDs", Icons.Default.Folder),
        Triple("dividend_calendar", "Dividend Calendar", Icons.Default.CalendarToday),
        Triple("audit_logs", "Compliance Logs", Icons.Default.History),
        Triple("admin_portal", "Admin Console", Icons.Default.Lock)
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(items) { (route, label, icon) ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .clickable { onSectionSelect(route) },
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(14.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(imageVector = icon, contentDescription = label, tint = JadeGreen, modifier = Modifier.size(32.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = label, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

// New sub-screen: Documents & Factsheets Viewer
@Composable
fun DocumentsScreen(viewModel: AuraViewModel) {
    val documents by viewModel.documents.collectAsStateWithLifecycle()
    var searchQuery by remember { mutableStateOf("") }

    val filteredDocs = documents.filter {
        it.docName.contains(searchQuery, ignoreCase = true) || it.fundSymbol.contains(searchQuery, ignoreCase = true)
    }

    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Search Factsheets, KIIDs, FMRs...") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
            if (filteredDocs.isEmpty()) {
                item {
                    Text("No official documents matched your query.", color = Color.Gray, fontSize = 13.sp, modifier = Modifier.padding(16.dp))
                }
            }

            items(filteredDocs) { doc ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(doc.docName, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NavyPrimary)
                                Text("${doc.docType} • Associated with: ${doc.fundSymbol}", fontSize = 11.sp, color = Color.Gray)
                            }

                            if (doc.isDownloaded) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Icon(Icons.Default.Check, contentDescription = "Local File", tint = JadeGreen, modifier = Modifier.size(16.dp))
                                    Text("Cached", color = JadeGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            } else {
                                Button(
                                    onClick = { viewModel.downloadDocument(doc.id, doc.docName) },
                                    colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                                    modifier = Modifier.height(30.dp)
                                ) {
                                    Icon(Icons.Default.ArrowDownward, contentDescription = "Download", tint = Color.White, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("PDF", fontSize = 11.sp)
                                }
                            }
                        }

                        if (doc.isDownloaded && doc.localPath != null) {
                            Text("Stored Offline: ${doc.localPath}", fontSize = 9.sp, color = Color.Gray, modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                }
            }
        }
    }
}

// New sub-screen: Dividend Calendar
@Composable
fun DividendCalendarScreen(viewModel: AuraViewModel) {
    val dividends by viewModel.dividends.collectAsStateWithLifecycle()

    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxSize()) {
        item {
            Text("Pakistan Dividend Calendar & Announcements", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
            Text("Track cash dividend rates, bonus allocations, and book closure (Ex-Dates).", fontSize = 11.sp, color = Color.Gray)
        }

        if (dividends.isEmpty()) {
            item {
                Text("No recent dividend distributions announced.", color = Color.Gray, fontSize = 13.sp)
            }
        }

        items(dividends) { div ->
            val formattedExDate = remember(div.exDividendDate) {
                java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date(div.exDividendDate))
            }
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(div.symbol, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
                        Text("Name: ${div.name}", fontSize = 11.sp, color = Color.Gray)
                        Text("Ex-Date: $formattedExDate", fontSize = 11.sp, color = Color.Gray)
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text("Rs. ${String.format("%.2f", div.ratePerUnit)} / Unit", fontWeight = FontWeight.Bold, color = JadeGreen, fontSize = 14.sp)
                        Text("Cash Dividend", fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

// New sub-screen: Compliance Audit Logs Viewer
@Composable
fun AuditLogsScreen(viewModel: AuraViewModel) {
    val logs by viewModel.auditLogs.collectAsStateWithLifecycle()
    var searchLogQuery by remember { mutableStateOf("") }

    val filteredLogs = logs.filter {
        it.action.contains(searchLogQuery, ignoreCase = true) || it.details.contains(searchLogQuery, ignoreCase = true)
    }

    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = searchLogQuery,
            onValueChange = { searchLogQuery = it },
            label = { Text("Filter Audit Trail...") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
            if (filteredLogs.isEmpty()) {
                item {
                    Text("No audit logs recorded.", color = Color.Gray, fontSize = 13.sp)
                }
            }

            items(filteredLogs) { log ->
                val formattedTime = remember(log.timestamp) {
                    java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", java.util.Locale.getDefault()).format(java.util.Date(log.timestamp))
                }
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(log.action, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = JadeGreen)
                            Text(formattedTime, fontSize = 10.sp, color = Color.Gray)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(log.details, fontSize = 11.sp, color = NavyPrimary)
                    }
                }
            }
        }
    }
}

// New sub-screen: Security Admin Console
@Composable
fun AdminPortalScreen(viewModel: AuraViewModel) {
    val isOnline by viewModel.isOnline.collectAsStateWithLifecycle()
    var mockNewsHeadline by remember { mutableStateOf("") }
    var mockNotifMsg by remember { mutableStateOf("") }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxSize()) {
        item {
            Text("SEC/Platform Administrative Control Panel", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
            Text("Simulate live system actions, network throttling, and regulatory notifications.", fontSize = 11.sp, color = Color.Gray)
        }

        // Live stats block
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = NavyDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("ADMIN SYSTEM HEALTH METRICS", fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("Active Terminal Node", color = Color.White, fontSize = 11.sp)
                            Text(if (isOnline) "🟢 ONLINE" else "🔴 OFFLINE", color = if (isOnline) JadeGreen else Color.Red, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Secured Database Cipher", color = Color.White, fontSize = 11.sp)
                            Text("AES-256-GCM (OK)", color = JadeGreen, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                }
            }
        }

        // Action: Broadcast Push Notification
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Trigger Broadcast Notification", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary)
                    OutlinedTextField(
                        value = mockNotifMsg,
                        onValueChange = { mockNotifMsg = it },
                        label = { Text("Notification Message") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            if (mockNotifMsg.isNotBlank()) {
                                viewModel.logAction("PUSH_BROADCAST", "Sent admin alert: $mockNotifMsg")
                                viewModel.refreshMarketData() // simulation trigger
                                mockNotifMsg = ""
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Send Broadcast Now")
                    }
                }
            }
        }

        // Action: Market rates simulation control
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Live Feeds Manual Trigger", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary)
                    Text("Trigger an instantaneous live sync to SBP, MUFAP and PSX endpoints.", fontSize = 11.sp, color = Color.Gray)
                    Button(
                        onClick = {
                            viewModel.refreshMarketData()
                            viewModel.logAction("FEED_MANUAL_REFRESH", "Manual administrative feed sync initiated")
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Force Official API Sync")
                    }
                }
            }
        }
    }
}

// --- Calculators Screen ---
@Composable
fun CalculatorsScreen() {
    var monthlySip by remember { mutableStateOf("5000") }
    var sipYears by remember { mutableStateOf("10") }
    var sipReturnRate by remember { mutableStateOf("14") }

    val sipMonths = (sipYears.toIntOrNull() ?: 10) * 12
    val monthlyRate = (sipReturnRate.toDoubleOrNull() ?: 14.0) / 100 / 12
    val sipAmount = monthlySip.toDoubleOrNull() ?: 5000.0

    // Compute future value of SIP
    val futureValue = if (monthlyRate > 0) {
        sipAmount * (((1 + monthlyRate).pow(sipMonths) - 1) / monthlyRate) * (1 + monthlyRate)
    } else {
        sipAmount * sipMonths
    }

    val totalPrincipal = sipAmount * sipMonths
    val totalWealthAccumulated = futureValue
    val wealthGained = totalWealthAccumulated - totalPrincipal

    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxSize()) {
        item {
            Text("Investment Calculators", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = NavyPrimary)
            Text("Estimate future compound growth, lumpsum, and custom planners.", fontSize = 12.sp, color = Color.Gray)
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("SIP / Installment Planner", fontWeight = FontWeight.Bold, color = NavyPrimary)

                    OutlinedTextField(
                        value = monthlySip,
                        onValueChange = { monthlySip = it },
                        label = { Text("Monthly Savings (Rs.)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = sipYears,
                        onValueChange = { sipYears = it },
                        label = { Text("Investment Horizon (Years)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = sipReturnRate,
                        onValueChange = { sipReturnRate = it },
                        label = { Text("Expected Yield / Year (%)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = NavyPrimary), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("ESTIMATED WEALTH SUMMARY", color = Color.White.copy(alpha = 0.5f), fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Text("Rs. ${String.format("%,.2f", totalWealthAccumulated)}", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("Total Capital Invested", color = Color.White.copy(alpha = 0.5f), fontSize = 11.sp)
                            Text("Rs. ${String.format("%,.0f", totalPrincipal)}", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Estimated Gain Amount", color = Color.White.copy(alpha = 0.5f), fontSize = 11.sp)
                            Text("Rs. ${String.format("%,.0f", wealthGained)}", color = JadeGreen, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // SIP Compounding Growth Custom Canvas Visual Chart
                    Text("Principal vs Interest Split", color = Color.White.copy(alpha = 0.7f), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Box(modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color.White.copy(alpha = 0.2f))
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val ratio = if (totalWealthAccumulated > 0) totalPrincipal / totalWealthAccumulated else 0.5
                            val splitWidth = (size.width * ratio).toFloat()
                            drawRect(
                                color = GoldAccent,
                                size = Size(splitWidth, size.height)
                            )
                            drawRect(
                                color = JadeGreen,
                                topLeft = Offset(splitWidth, 0f),
                                size = Size(size.width - splitWidth, size.height)
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(GoldAccent))
                            Text("Invested: Rs. ${String.format("%,.0f", totalPrincipal)}", color = Color.White.copy(alpha = 0.7f), fontSize = 9.sp)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(JadeGreen))
                            Text("Gains: Rs. ${String.format("%,.0f", wealthGained)}", color = Color.White.copy(alpha = 0.7f), fontSize = 9.sp)
                        }
                    }
                }
            }
        }
    }
}

// --- AMCs Directory Screen ---
@Composable
fun AmcDirectoryScreen(viewModel: AuraViewModel) {
    val uriHandler = androidx.compose.ui.platform.LocalUriHandler.current

    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxSize()) {
        item {
            Text("Asset Management Companies (AMCs)", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = NavyPrimary)
            Text("Directory of Pakistan SECP registered asset managers with official digital onboarding portals.", fontSize = 12.sp, color = Color.Gray)
        }

        items(viewModel.amcs) { amc ->
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(amc.shortName, fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 16.sp)
                        Box(modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(GoldAccent.copy(alpha = 0.2f)).padding(horizontal = 6.dp, vertical = 2.dp)) {
                            Text(amc.rating, color = Color(0xFFD97706), fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Text(amc.name, fontSize = 12.sp, color = Color.Gray)
                    Text(amc.profile, fontSize = 11.sp, color = NavyPrimary, lineHeight = 16.sp)

                    Divider(modifier = Modifier.padding(vertical = 4.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Est. Established:", fontSize = 11.sp, color = Color.Gray)
                        Text(amc.established, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NavyPrimary)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Contact Center:", fontSize = 11.sp, color = Color.Gray)
                        Text(amc.phone, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = JadeGreen)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Website URL:", fontSize = 11.sp, color = Color.Gray)
                        Text(amc.website, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = ConventionalBlue)
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    val onboardingUrl = when (amc.shortName) {
                        "Meezan Funds" -> "https://www.almeezangroup.com/open-an-account/"
                        "NBP Funds" -> "https://www.nbpfunds.com/open-digital-account/"
                        "UBL Funds" -> "https://www.ublfunds.com.pk/digital-account-opening/"
                        "MCB-AH Funds" -> "https://www.mcbah.com/open-digital-account/"
                        "HBL Funds" -> "https://www.hblasset.com/onboarding/"
                        "Alfalah Funds" -> "https://www.alfalahghp.com/invest-now/"
                        else -> amc.website
                    }

                    Button(
                        onClick = { uriHandler.openUri(onboardingUrl) },
                        colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.White)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Open SECP Digital Onboarding", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
    }
}

// --- Watchlist Screen ---
@Composable
fun WatchlistScreen(viewModel: AuraViewModel) {
    val watchlist by viewModel.watchlist.collectAsStateWithLifecycle()

    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxSize()) {
        item {
            Text("Watchlist Favorites", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = NavyPrimary)
            Text("Assets favorited for quick price alerts monitoring.", fontSize = 12.sp, color = Color.Gray)
        }

        if (watchlist.isEmpty()) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = GoldAccent.copy(alpha = 0.4f), modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Watchlist is currently empty.", fontSize = 13.sp, color = Color.Gray)
                    }
                }
            }
        } else {
            items(watchlist) { item ->
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
                    Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Text(item.symbol, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
                            Text(item.name, fontSize = 11.sp, color = Color.Gray)
                        }
                        IconButton(onClick = { viewModel.toggleWatchlist(item.symbol, item.name, item.assetType) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Remove", tint = Color.Red.copy(alpha = 0.6f))
                        }
                    }
                }
            }
        }
    }
}

// --- Price Alerts Screen ---
@Composable
fun AlertsScreen(viewModel: AuraViewModel) {
    val alerts by viewModel.priceAlerts.collectAsStateWithLifecycle()

    var alertSymbol by remember { mutableStateOf("") }
    var targetPriceInput by remember { mutableStateOf("") }
    var isAboveToggle by remember { mutableStateOf(true) }

    val context = LocalContext.current

    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxSize()) {
        item {
            Text("Price Alerts Setup", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = NavyPrimary)
            Text("Establish limits to receive trigger notices on stocks or funds.", fontSize = 12.sp, color = Color.Gray)
        }

        // Setup form
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Setup New Price Alert Trigger", fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 14.sp)

                    OutlinedTextField(
                        value = alertSymbol,
                        onValueChange = { alertSymbol = it },
                        label = { Text("Asset Symbol (e.g. MIF, SYS)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = targetPriceInput,
                        onValueChange = { targetPriceInput = it },
                        label = { Text("Target Price (PKR)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Trigger condition:", fontSize = 13.sp, color = Color.Gray)
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isAboveToggle) JadeGreen else Color.White)
                                .border(1.dp, JadeGreen, RoundedCornerShape(8.dp))
                                .clickable { isAboveToggle = true }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text("When Goes Above", fontSize = 11.sp, color = if (isAboveToggle) Color.White else JadeGreen, fontWeight = FontWeight.Bold)
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (!isAboveToggle) JadeGreen else Color.White)
                                .border(1.dp, JadeGreen, RoundedCornerShape(8.dp))
                                .clickable { isAboveToggle = false }
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text("When Drops Below", fontSize = 11.sp, color = if (!isAboveToggle) Color.White else JadeGreen, fontWeight = FontWeight.Bold)
                        }
                    }

                    Button(
                        onClick = {
                            val price = targetPriceInput.toDoubleOrNull()
                            if (alertSymbol.isNotBlank() && price != null && price > 0) {
                                viewModel.addAlert(alertSymbol.uppercase(), alertSymbol.uppercase() + " Asset", price, isAboveToggle)
                                alertSymbol = ""
                                targetPriceInput = ""
                                Toast.makeText(context, "Price Alert Set!", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "Please enter valid symbol & target price", Toast.LENGTH_SHORT).show()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Create Price Alert Trigger")
                    }
                }
            }
        }

        // Active Alerts List
        item {
            Text("ACTIVE ALERTS STATUS", fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 12.sp, letterSpacing = 1.sp)
        }

        if (alerts.isEmpty()) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth()) {
                    Box(modifier = Modifier.padding(24.dp), contentAlignment = Alignment.Center) {
                        Text("No active price alerts set.", color = Color.Gray, fontSize = 13.sp)
                    }
                }
            }
        } else {
            items(alerts) { alert ->
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
                    Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(alert.symbol, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NavyPrimary)
                                Box(modifier = Modifier.clip(RoundedCornerShape(4.dp)).background(if (alert.isActive) JadeGreen.copy(alpha = 0.15f) else Color.Gray.copy(alpha = 0.15f)).padding(horizontal = 6.dp, vertical = 2.dp)) {
                                    Text(if (alert.isActive) "ACTIVE" else "TRIGGERED", color = if (alert.isActive) JadeGreen else Color.Gray, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            val condText = if (alert.isAbove) "Goes above" else "Drops below"
                            Text("Target: $condText Rs. ${String.format("%.2f", alert.targetPrice)}", fontSize = 11.sp, color = Color.Gray)
                        }

                        IconButton(onClick = { viewModel.deleteAlert(alert.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete Alert", tint = Color.Red.copy(alpha = 0.6f))
                        }
                    }
                }
            }
        }
    }
}

// --- Settings Screen ---
@Composable
fun SettingsScreen(viewModel: AuraViewModel) {
    val settings by viewModel.userSettings.collectAsStateWithLifecycle()
    val session by viewModel.userSession.collectAsStateWithLifecycle()
    val isOnline by viewModel.isOnline.collectAsStateWithLifecycle()
    val isSynced by viewModel.isCloudSynced.collectAsStateWithLifecycle()

    var name by remember(settings) { mutableStateOf(settings?.userName ?: "Valued Investor") }
    var email by remember(settings) { mutableStateOf(settings?.email ?: "investor@pakistan.pk") }
    var phone by remember(settings) { mutableStateOf(settings?.phone ?: "+92-300-1234567") }

    var useBiometrics by remember(settings) { mutableStateOf(settings?.useBiometrics ?: false) }
    var notifyNav by remember(settings) { mutableStateOf(settings?.notificationNavEnabled ?: true) }
    var notifyDividend by remember(settings) { mutableStateOf(settings?.notificationDividendEnabled ?: true) }
    var notifyNews by remember(settings) { mutableStateOf(settings?.notificationMarketNewsEnabled ?: true) }

    // Customization and bilingual parameters
    var isUrdu by remember { mutableStateOf(false) }
    var selectedCurrency by remember { mutableStateOf("PKR") }
    var refreshInterval by remember { mutableStateOf("5 Min") }

    // Forms control state
    var inputEmail by remember { mutableStateOf("") }
    var inputPassword by remember { mutableStateOf("") }
    var inputPhone by remember { mutableStateOf("") }
    var inputSmsCode by remember { mutableStateOf("") }
    var showEmailForm by remember { mutableStateOf(false) }
    var showPhoneForm by remember { mutableStateOf(false) }

    val context = LocalContext.current

    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.fillMaxSize()) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text(if (isUrdu) "ترجیحات اور سیکورٹی" else "Settings & Security", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = NavyPrimary)
                    Text(if (isUrdu) "اپنے اکاؤنٹ، بائیو میٹرک اور خود کار ہم آہنگی کی تشکیل کریں۔" else "Configure credentials, biometrics, language and cloud synchronization.", fontSize = 11.sp, color = Color.Gray)
                }
                TextButton(onClick = { isUrdu = !isUrdu }) {
                    Text(if (isUrdu) "English" else "اردو (Urdu)", fontWeight = FontWeight.Bold, color = JadeGreen)
                }
            }
        }

        // Live status and synchronizer bar
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isOnline) JadeGreen.copy(alpha = 0.05f) else Color.Red.copy(alpha = 0.05f)),
                modifier = Modifier.fillMaxWidth(),
                border = BorderStroke(1.dp, if (isOnline) JadeGreen.copy(alpha = 0.3f) else Color.Red.copy(alpha = 0.3f))
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(if (isOnline) JadeGreen else Color.Red))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isOnline) (if (isUrdu) "آن لائن - محفوظ طریقے سے منسلک ہے" else "ONLINE - Securely Connected") else (if (isUrdu) "آف لائن - لوکل کیش استعمال ہو رہا ہے" else "OFFLINE - Using Local Room Cache"),
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = if (isOnline) JadeGreen else Color.Red
                        )
                        Text(
                            text = if (isSynced) (if (isUrdu) "تمام ڈیٹا کلاؤڈ اسٹوریج پر محفوظ ہے" else "All local investment data is consistent with Node.js/Firebase Cloud Sync") else (if (isUrdu) "تبدیلیوں کی ہم آہنگی کی جا رہی ہے..." else "Synchronizing local ledgers..."),
                            fontSize = 11.sp,
                            color = Color.DarkGray
                        )
                    }
                    if (isOnline) {
                        IconButton(onClick = { viewModel.triggerCloudSync() }) {
                            Icon(
                                imageVector = if (isSynced) Icons.Default.CheckCircle else Icons.Default.Refresh,
                                contentDescription = "Sync",
                                tint = if (isSynced) JadeGreen else GoldAccent,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }

        // Security Accounts Block
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(if (isUrdu) "سیکیورٹی اور کلاؤڈ مینیجر" else "Security & Account Manager", fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 14.sp)

                    if (session.isLoggedIn) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(44.dp).clip(CircleShape).background(NavyPrimary.copy(alpha = 0.1f)), contentAlignment = Alignment.Center) {
                                Text(session.displayName?.take(2)?.uppercase() ?: "IP", fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 16.sp)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(session.displayName ?: "Authorized Investor", fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 14.sp)
                                Text(session.email ?: "investor@pk.pro", fontSize = 11.sp, color = Color.Gray)
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Icon(Icons.Default.Verified, contentDescription = null, tint = JadeGreen, modifier = Modifier.size(12.dp))
                                    Text(if (isUrdu) "تصدیق شدہ (${session.provider})" else "Verified with ${session.provider}", fontSize = 10.sp, color = JadeGreen, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        Divider(modifier = Modifier.padding(vertical = 4.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { viewModel.triggerCloudSync() },
                                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.CloudSync, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isUrdu) "کلاؤڈ سنک" else "Cloud Sync", fontSize = 11.sp)
                            }

                            Button(
                                onClick = { viewModel.logout() },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red.copy(alpha = 0.1f), contentColor = Color.Red),
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.Logout, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isUrdu) "لاگ آؤٹ" else "Logout Secure", fontSize = 11.sp)
                            }
                        }
                    } else {
                        Text(if (isUrdu) "کلاؤڈ پر پورٹ فولیو محفوظ کرنے کے لیے سائن ان کریں:" else "Sign in to activate real-time cross-device cloud synchronization:", fontSize = 11.sp, color = Color.Gray)

                        Button(
                            onClick = {
                                viewModel.loginWithGoogle {
                                    Toast.makeText(context, "Successfully Logged in with Google!", Toast.LENGTH_SHORT).show()
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF3F4F6), contentColor = Color.Black),
                            modifier = Modifier.fillMaxWidth(),
                            border = BorderStroke(1.dp, Color.LightGray),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("🌐 " + (if (isUrdu) "گوگل کے ساتھ سائن ان کریں" else "Sign in with Google Account"))
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    showEmailForm = !showEmailForm
                                    showPhoneForm = false
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isUrdu) "ای میل لاگ ان" else "Email Login", fontSize = 11.sp)
                            }

                            Button(
                                onClick = {
                                    showPhoneForm = !showPhoneForm
                                    showEmailForm = false
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = ConventionalBlue),
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isUrdu) "فون او ٹی پی" else "Phone OTP", fontSize = 11.sp)
                            }
                        }

                        if (showEmailForm) {
                            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB)), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("Secure Email Accounts", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary)
                                    OutlinedTextField(
                                        value = inputEmail,
                                        onValueChange = { inputEmail = it },
                                        label = { Text("Email Address") },
                                        modifier = Modifier.fillMaxWidth(),
                                        singleLine = true
                                    )
                                    OutlinedTextField(
                                        value = inputPassword,
                                        onValueChange = { inputPassword = it },
                                        label = { Text("Password (6+ chars)") },
                                        modifier = Modifier.fillMaxWidth(),
                                        singleLine = true
                                    )
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Button(
                                            onClick = {
                                                viewModel.loginWithEmail(inputEmail, inputPassword, {
                                                    Toast.makeText(context, "Welcome back!", Toast.LENGTH_SHORT).show()
                                                }, { err ->
                                                    Toast.makeText(context, "Error: $err", Toast.LENGTH_LONG).show()
                                                })
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text("Login")
                                        }
                                        Button(
                                            onClick = {
                                                viewModel.signUpWithEmail(inputEmail, inputPassword, name, {
                                                    Toast.makeText(context, "Account Registered Successfully!", Toast.LENGTH_SHORT).show()
                                                }, { err ->
                                                    Toast.makeText(context, "Error: $err", Toast.LENGTH_LONG).show()
                                                })
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text("Register")
                                        }
                                    }
                                }
                            }
                        }

                        if (showPhoneForm) {
                            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFF9FAFB)), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("Phone SMS Verification Portal", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NavyPrimary)
                                    OutlinedTextField(
                                        value = inputPhone,
                                        onValueChange = { inputPhone = it },
                                        label = { Text("Mobile Number") },
                                        modifier = Modifier.fillMaxWidth(),
                                        singleLine = true
                                    )
                                    OutlinedTextField(
                                        value = inputSmsCode,
                                        onValueChange = { inputSmsCode = it },
                                        label = { Text("Verification OTP Code (Simulate: 123456)") },
                                        modifier = Modifier.fillMaxWidth(),
                                        singleLine = true
                                    )
                                    Button(
                                        onClick = {
                                            viewModel.loginWithPhone(inputPhone, inputSmsCode, {
                                                Toast.makeText(context, "Phone Verified Successfully!", Toast.LENGTH_SHORT).show()
                                            }, { err ->
                                                Toast.makeText(context, "Error: $err", Toast.LENGTH_LONG).show()
                                            })
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Verify SMS OTP")
                                    }
                                }
                            }
                        }

                        Button(
                            onClick = {
                                viewModel.loginWithBiometrics({
                                    Toast.makeText(context, "Biometrics Lock Configured & Verified!", Toast.LENGTH_SHORT).show()
                                }, { err ->
                                    Toast.makeText(context, err, Toast.LENGTH_SHORT).show()
                                })
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary.copy(alpha = 0.08f), contentColor = NavyPrimary),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(Icons.Default.Fingerprint, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isUrdu) "فنگر پرنٹ لاک سے ان لاک کریں" else "Quick Biometric Login Setup")
                        }
                    }
                }
            }
        }

        // Profile details Card
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(if (isUrdu) "لوکل کسٹمر پروفائل" else "User Profile Information", fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 14.sp)

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text(if (isUrdu) "مکمل نام" else "Full Name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text(if (isUrdu) "ای میل ایڈریس" else "Email Address") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text(if (isUrdu) "فون نمبر" else "Phone Number") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
            }
        }

        // Security Options Card
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(2.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(if (isUrdu) "ترجیحات اور یاد دہانیاں" else "Preferences & Notifications", fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 14.sp)

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isUrdu) "ڈیفالٹ کرنسی" else "Default Currency Display", fontSize = 13.sp, color = NavyPrimary)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("PKR", "USD").forEach { cur ->
                                FilterChip(
                                    selected = selectedCurrency == cur,
                                    onClick = { selectedCurrency = cur },
                                    label = { Text(cur, fontSize = 10.sp) }
                                )
                            }
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isUrdu) "ڈیٹا اپ ڈیٹ کا وقفہ" else "Data Refresh Interval", fontSize = 13.sp, color = NavyPrimary)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("Manual", "5 Min", "15 Min").forEach { interval ->
                                FilterChip(
                                    selected = refreshInterval == interval,
                                    onClick = { refreshInterval = interval },
                                    label = { Text(interval, fontSize = 10.sp) }
                                )
                            }
                        }
                    }

                    Divider(modifier = Modifier.padding(vertical = 4.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isUrdu) "بایومیٹرک فنگر پرنٹ لاک" else "Biometric Fingerprint Lock", fontSize = 13.sp, color = NavyPrimary)
                        Switch(checked = useBiometrics, onCheckedChange = { useBiometrics = it })
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isUrdu) "NAV قیمت کے نوٹیفیکیشنز" else "NAV Price Update Notifications", fontSize = 13.sp, color = NavyPrimary)
                        Switch(checked = notifyNav, onCheckedChange = { notifyNav = it })
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isUrdu) "ڈویڈنڈ اور منافع کے نوٹس" else "Dividend & Payout Notifications", fontSize = 13.sp, color = NavyPrimary)
                        Switch(checked = notifyDividend, onCheckedChange = { notifyDividend = it })
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(if (isUrdu) "معاشی خبریں اور SBP الرٹس" else "Economic & Market News Notices", fontSize = 13.sp, color = NavyPrimary)
                        Switch(checked = notifyNews, onCheckedChange = { notifyNews = it })
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {
                            viewModel.updateProfile(name, email, phone, "", useBiometrics, notifyNav, notifyDividend, notifyNews)
                            Toast.makeText(context, "Settings saved successfully", Toast.LENGTH_SHORT).show()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = JadeGreen),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (isUrdu) "ترجیحات محفوظ کریں" else "Save Configuration Settings")
                    }
                }
            }
        }
    }
}
