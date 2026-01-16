package com.tajwidmonitor.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tajwidmonitor.R
import com.tajwidmonitor.data.model.UserRole
import com.tajwidmonitor.data.model.UserStatus
import com.tajwidmonitor.ui.components.*
import androidx.compose.foundation.Image

/**
 * Login Screen
 */
@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit,
    onLoginSuccess: (role: String) -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    
    // Initial role selection
    LaunchedEffect(Unit) {
        viewModel.setLoginMode(true)
    }
    
    // Handle login events
    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is AuthEvent.LoginSuccess -> {
                    // Check user status before navigating
                    if (event.user.status == UserStatus.ACTIVE) {
                        onLoginSuccess(event.user.role.name.lowercase())
                    } else if (event.user.status == UserStatus.REJECTED) {
                        onLoginSuccess("rejected")
                    } else {
                        // Pass "pending" to route to PendingApprovalScreen via NavGraph logic
                        onLoginSuccess("pending")
                    }
                }
                else -> {}
            }
        }
    }
    
    // Google Sign In Launcher
    val context = androidx.compose.ui.platform.LocalContext.current
    val googleSignInLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == android.app.Activity.RESULT_OK) {
            val task = com.google.android.gms.auth.api.signin.GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                val account = task.getResult(com.google.android.gms.common.api.ApiException::class.java)
                if (account != null) {
                    val googleId = account.id
                    val name = account.displayName ?: ""
                    val photoUrl = account.photoUrl?.toString()
                    
                    if (googleId != null) {
                        viewModel.googleLogin(googleId, name, photoUrl)
                    }
                }
            } catch (e: Exception) {
                // Handle error
                e.printStackTrace()
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(48.dp))
            
            // App Logo
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        shape = MaterialTheme.shapes.large
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo",
                    modifier = Modifier.padding(16.dp).fillMaxSize()
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Title
            Text(
                text = stringResource(R.string.login_title),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onBackground
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Subtitle
            Text(
                text = stringResource(R.string.login_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Username Field
            TajwidTextField(
                value = username,
                onValueChange = { username = it },
                label = "Username",
                placeholder = "your_username",
                leadingIcon = Icons.Outlined.AccountCircle,
                isError = uiState.error != null
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Password Field
            TajwidPasswordField(
                value = password,
                onValueChange = { 
                    password = it
                    if (uiState.error != null) viewModel.clearError()
                },
                label = stringResource(R.string.login_password),
                leadingIcon = Icons.Outlined.Lock,
                isError = uiState.error != null,
                errorMessage = uiState.error,
                imeAction = ImeAction.Done,
                onImeAction = {
                    if (username.isNotBlank() && password.isNotBlank()) {
                        viewModel.login(username, password)
                    }
                }
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Forgot Password
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = stringResource(R.string.login_forgot_password),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable { /* TODO: Navigate to forgot password */ }
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Login Button
            TajwidPrimaryButton(
                text = stringResource(R.string.login_button),
                onClick = {
                    viewModel.login(username, password)
                },
                loading = uiState.isLoading,
                enabled = username.isNotBlank() && password.isNotBlank() && !uiState.isLoading
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Divider with text
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                )
                Text(
                    text = stringResource(R.string.login_or_continue),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Social Login Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                // Google
                SocialLoginButton(
                    icon = "G",
                    onClick = { 
                        // Start Google Sign In
                        // NOTE: You need to configure Google Sign In in Developer Console and get Client ID
                        // For now we use a placeholder or assume it's configured in strings
                        // val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                        //    .requestEmail()
                        //    .requestIdToken("YOUR_SERVER_CLIENT_ID") // Replace with actual Client ID
                        //    .build()
                        // val googleSignInClient = GoogleSignIn.getClient(context, gso)
                        // googleSignInLauncher.launch(googleSignInClient.signInIntent)

                        // Simplified for demonstration if no client ID available locally:
                        try {
                             val gso = com.google.android.gms.auth.api.signin.GoogleSignInOptions.Builder(com.google.android.gms.auth.api.signin.GoogleSignInOptions.DEFAULT_SIGN_IN)
                                .requestEmail()
                                // .requestIdToken("YOUR_CLIENT_ID") 
                                .build()
                            val client = com.google.android.gms.auth.api.signin.GoogleSignIn.getClient(context, gso)
                            googleSignInLauncher.launch(client.signInIntent)
                        } catch(e: Exception) {
                            e.printStackTrace()
                        }
                    }
                )
                
                Spacer(modifier = Modifier.width(16.dp))
                
                // Apple
                SocialLoginButton(
                    icon = "A", // Placeholder for Apple
                    onClick = { /* TODO: Apple Sign In */ }
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Register link
            Text(
                text = buildAnnotatedString {
                    append(stringResource(R.string.login_no_account))
                    append(" ")
                    withStyle(SpanStyle(
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )) {
                        append(stringResource(R.string.login_register))
                    }
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                modifier = Modifier.clickable { onNavigateToRegister() }
            )
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SocialLoginButton(
    icon: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .size(56.dp)
            .clip(CircleShape)
            .clickable { onClick() },
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        shadowElevation = 2.dp
    ) {
        Box(
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = icon,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
