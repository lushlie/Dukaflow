package com.lushlie.dukaflow.ui.screens.intent

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.lushlie.dukaflow.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntentScreen(navController: NavController) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Merchant Support & Actions", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SageGreen)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(CreamBg)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Quick Support & Communications",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = CharcoalText
            )

            Text(
                text = "Tap any action below to trigger system intents for calling, messaging, emailing, or sharing.",
                fontSize = 14.sp,
                color = CharcoalMuted
            )

            Spacer(modifier = Modifier.height(8.dp))

            IntentActionCard(
                title = "Call Support Hotline",
                subtitle = "Direct call to DukaFlow merchant support desk",
                icon = Icons.Default.Call,
                badgeColor = SageGreenLight,
                iconColor = SageGreenDark,
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+254700000000"))
                    context.startActivity(intent)
                }
            )

            IntentActionCard(
                title = "Send SMS Inquiry",
                subtitle = "Compose text message to merchant desk",
                icon = Icons.Default.Email,
                badgeColor = DustyBlueLight,
                iconColor = DustyBlueDark,
                onClick = {
                    val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:+254700000000")).apply {
                        putExtra("sms_body", "Hello DukaFlow Support, I need help with my store setup.")
                    }
                    context.startActivity(intent)
                }
            )

            IntentActionCard(
                title = "Email Help Desk",
                subtitle = "Send formal email to support@dukaflow.com",
                icon = Icons.Default.Email,
                badgeColor = DustyBlueLight,
                iconColor = DustyBlueDark,
                onClick = {
                    val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:support@dukaflow.com")).apply {
                        putExtra(Intent.EXTRA_SUBJECT, "DukaFlow App Support Inquiry")
                    }
                    context.startActivity(intent)
                }
            )

            IntentActionCard(
                title = "Share DukaFlow App",
                subtitle = "Recommend DukaFlow to fellow merchants",
                icon = Icons.Default.Share,
                badgeColor = SageGreenLight,
                iconColor = SageGreenDark,
                onClick = {
                    val sendIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, "Check out DukaFlow for inventory and retail store management!")
                        type = "text/plain"
                    }
                    val shareIntent = Intent.createChooser(sendIntent, "Share DukaFlow via")
                    context.startActivity(shareIntent)
                }
            )
        }
    }
}

@Composable
fun IntentActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    badgeColor: Color,
    iconColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CreamSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = badgeColor,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = title, tint = iconColor, modifier = Modifier.size(24.dp))
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = CharcoalText
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    fontSize = 13.sp,
                    color = CharcoalMuted
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IntentScreenPreview() {
    IntentScreen(rememberNavController())
}
