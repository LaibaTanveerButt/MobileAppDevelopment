package com.example.taskflow.task

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskflow.R // 🌟 Natively links to your app's local drawable asset catalog folder
import com.example.taskflow.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2000) // Show logo for 2 sweet seconds before fading into login screen
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepVelvetBackdrop), // Matching premium onyx background hue
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // 🎨 🌟 YOUR CUSTOM BRAND LOGO EMBEDDED HERE
            Image(
                painter = painterResource(id = R.drawable.app_logo),
                contentDescription = "TaskFlow Premium Branding Logo",
                modifier = Modifier
                    .size(180.dp) // Perfect size layout balance
                    .padding(bottom = 16.dp)
            )

            // App Branding Typography Title Label
            Text(
                text = "TaskFlow",
                style = TextStyle(
                    color = CrispWhiteText,
                    fontWeight = FontWeight.Bold,
                    fontSize = 32.sp,
                    letterSpacing = 1.sp
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Premium Subtext Tagline Label
            Text(
                text = "Premium Task Management",
                style = TextStyle(
                    color = SoftMutedGrayText,
                    fontSize = 14.sp
                )
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Clean dynamic loading indicator matching Dribbble theme accents
            CircularProgressIndicator(
                color = RoyalIndigoPrimary,
                strokeWidth = 3.dp,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}
