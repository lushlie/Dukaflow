package com.lushlie.dukaflow.ui.screens.splash

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.lushlie.dukaflow.R
import com.lushlie.dukaflow.data.AuthViewModel
import com.lushlie.dukaflow.navigation.ROUTE_HOME1
import com.lushlie.dukaflow.navigation.ROUTE_ONBOARD1
import com.lushlie.dukaflow.navigation.ROUTE_SPLASH
import com.lushlie.dukaflow.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    val context = LocalContext.current
    val authViewModel = remember { AuthViewModel(navController, context) }

    var startAnimation by remember { mutableStateOf(false) }
    val scaleAnim by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0.6f,
        animationSpec = tween(durationMillis = 800, easing = FastOutSlowInEasing),
        label = "Logo Scale"
    )
    val alphaAnim by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 800),
        label = "Logo Alpha"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(2000)
        if (authViewModel.isLoggedIn()) {
            navController.navigate(ROUTE_HOME1) {
                popUpTo(ROUTE_SPLASH) { inclusive = true }
            }
        } else {
            navController.navigate(ROUTE_ONBOARD1) {
                popUpTo(ROUTE_SPLASH) { inclusive = true }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamBg),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .scale(scaleAnim)
                .alpha(alphaAnim)
                .padding(24.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 8.dp,
                modifier = Modifier.size(150.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.icon),
                        contentDescription = "Dukaflow Logo",
                        modifier = Modifier
                            .size(110.dp)
                            .padding(8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "DukaFlow",
                fontSize = 42.sp,
                fontWeight = FontWeight.ExtraBold,
                color = CharcoalText,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Manage your shop seamlessly",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = DustyBlueDark
            )

            Spacer(modifier = Modifier.height(44.dp))

            CircularProgressIndicator(
                color = SageGreen,
                strokeWidth = 3.dp,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen(rememberNavController())
}
