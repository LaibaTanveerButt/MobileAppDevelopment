package com.example.taskflow.task.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.taskflow.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    onContinueAsGuest: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepVelvetBackdrop)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(28.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Welcome Back",
                style = MaterialTheme.typography.displaySmall,
                color = CrispWhiteText,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Sign in to manage your tasks flawlessly",
                style = MaterialTheme.typography.bodyLarge,
                color = HighVisibilityLabel
            )

            Spacer(modifier = Modifier.height(36.dp))

            // ✉️ Email Input Field Container
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address", fontWeight = FontWeight.Medium) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = CrispWhiteText,
                    fontWeight = FontWeight.SemiBold
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = CrispWhiteText,
                    unfocusedTextColor = CrispWhiteText,
                    focusedContainerColor = GlassySurfaceCard,
                    unfocusedContainerColor = GlassySurfaceCard,
                    focusedBorderColor = RoyalIndigoPrimary,
                    unfocusedBorderColor = SoftMutedGrayText.copy(alpha = 0.5f),
                    focusedLabelColor = RoyalIndigoPrimary,
                    unfocusedLabelColor = HighVisibilityLabel
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            // 🔒 Password Input Field Container
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password", fontWeight = FontWeight.Medium) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    color = CrispWhiteText,
                    fontWeight = FontWeight.SemiBold
                ),
                trailingIcon = {
                    IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                        Text(text = if (isPasswordVisible) "🙈" else "👁️")
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = CrispWhiteText,
                    unfocusedTextColor = CrispWhiteText,
                    focusedContainerColor = GlassySurfaceCard,
                    unfocusedContainerColor = GlassySurfaceCard,
                    focusedBorderColor = RoyalIndigoPrimary,
                    unfocusedBorderColor = SoftMutedGrayText.copy(alpha = 0.5f),
                    focusedLabelColor = RoyalIndigoPrimary,
                    unfocusedLabelColor = HighVisibilityLabel
                )
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Main Action Button Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onLoginSuccess,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RoyalIndigoPrimary,
                        contentColor = CrispWhiteText
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                ) {
                    Text("Sign In", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.width(12.dp))

                FilledIconButton(
                    onClick = { /* Biometric Action */ },
                    shape = RoundedCornerShape(12.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = GlassySurfaceCard
                    ),
                    modifier = Modifier.size(54.dp)
                ) {
                    Text("🧬")
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Visual Section Divider
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(modifier = Modifier.weight(1f), color = SoftMutedGrayText.copy(alpha = 0.3f))
                Text(text = "  or  ", style = MaterialTheme.typography.bodyMedium, color = SoftMutedGrayText)
                HorizontalDivider(modifier = Modifier.weight(1f), color = SoftMutedGrayText.copy(alpha = 0.3f))
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Google Button Container Placement
            GoogleSignInButton(onClick = onLoginSuccess)

            Spacer(modifier = Modifier.height(36.dp))

            // Navigation Text Redirections
            TextButton(onClick = onNavigateToSignUp) {
                Text("New here? Create Account", color = RoyalIndigoPrimary, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(onClick = onContinueAsGuest) {
                Text(
                    text = "Continue as Guest",
                    textDecoration = TextDecoration.Underline,
                    color = CoralOrangeSecondary,
                    fontWeight = FontWeight.Medium,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun GoogleSignInButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        colors = ButtonDefaults.outlinedButtonColors(contentColor = CrispWhiteText),
        border = BorderStroke(1.5.dp, SoftMutedGrayText.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text("G ", color = CoralOrangeSecondary, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text("Continue with Google", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
