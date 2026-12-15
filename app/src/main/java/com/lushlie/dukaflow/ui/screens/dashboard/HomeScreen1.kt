package com.lushlie.dukaflow.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.lushlie.dukaflow.data.AuthViewModel
import com.lushlie.dukaflow.navigation.ROUTE_ADD_PRODUCT
import com.lushlie.dukaflow.navigation.ROUTE_INTENT
import com.lushlie.dukaflow.navigation.ROUTE_UPLOAD_ORDER
import com.lushlie.dukaflow.navigation.ROUTE_VIEW_ORDER
import com.lushlie.dukaflow.navigation.ROUTE_VIEW_PRODUCTS
import com.lushlie.dukaflow.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen1(navController: NavController) {
    val context = LocalContext.current
    val authViewModel = remember { AuthViewModel(navController, context) }
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = CircleShape,
                            color = SageGreen,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    Icons.Default.Person,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "DukaFlow Merchant",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = CreamBg
                            )
                            Text(
                                text = "Store Workspace",
                                fontSize = 12.sp,
                                color = DustyBlue
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CharcoalDark),
                actions = {
                    IconButton(onClick = { authViewModel.logout() }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Logout",
                            tint = CreamBg
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = SageGreen, indicatorColor = SageGreenLight)
                )
                NavigationBarItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Products") },
                    label = { Text("Products") },
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        navController.navigate(ROUTE_VIEW_PRODUCTS)
                    },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = SageGreen, indicatorColor = SageGreenLight)
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Orders") },
                    label = { Text("Orders") },
                    selected = selectedTab == 2,
                    onClick = {
                        selectedTab = 2
                        navController.navigate(ROUTE_VIEW_ORDER)
                    },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = SageGreen, indicatorColor = SageGreenLight)
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(CreamBg)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero Welcome Banner with Sage Green Gradient
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(SageGreen, SageGreenDark)
                            )
                        )
                        .padding(22.dp)
                ) {
                    Column {
                        Text(
                            text = "Welcome Back! 👋",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Manage your product catalog, customer orders, and shop actions seamlessly.",
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.9f),
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            Text(
                text = "Quick Dashboard Actions",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = CharcoalText,
                modifier = Modifier.padding(top = 8.dp)
            )

            // Grid Action Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DashboardCard(
                    title = "View Catalog",
                    subtitle = "Browse Products",
                    icon = Icons.AutoMirrored.Filled.List,
                    badgeColor = SageGreenLight,
                    iconColor = SageGreenDark,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(ROUTE_VIEW_PRODUCTS) }
                )

                DashboardCard(
                    title = "Add Product",
                    subtitle = "Create New Item",
                    icon = Icons.Default.Add,
                    badgeColor = DustyBlueLight,
                    iconColor = DustyBlueDark,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(ROUTE_ADD_PRODUCT) }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DashboardCard(
                    title = "Place Order",
                    subtitle = "Customer Sale",
                    icon = Icons.Default.ShoppingCart,
                    badgeColor = DustyBlueLight,
                    iconColor = DustyBlueDark,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(ROUTE_UPLOAD_ORDER) }
                )

                DashboardCard(
                    title = "View Orders",
                    subtitle = "Order History",
                    icon = Icons.AutoMirrored.Filled.List,
                    badgeColor = SageGreenLight,
                    iconColor = SageGreenDark,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(ROUTE_VIEW_ORDER) }
                )
            }

            // Support & Intents Banner Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.navigate(ROUTE_INTENT) },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = CreamSurface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = DustyBlueLight,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.AutoMirrored.Filled.Send,
                                contentDescription = "Actions",
                                tint = DustyBlueDark
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text = "Merchant Communications & Actions",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = CharcoalText
                        )
                        Text(
                            text = "Call hotline, SMS, Email support desk & Share app",
                            fontSize = 12.sp,
                            color = CharcoalMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    badgeColor: Color,
    iconColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CreamSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = badgeColor,
                modifier = Modifier.size(42.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = title, tint = iconColor)
                }
            }

            Column {
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = CharcoalText
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = CharcoalMuted
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreen1Preview() {
    HomeScreen1(rememberNavController())
}
