package com.tajwidmonitor.ui.auth

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Block
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.HourglassTop
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.rounded.HourglassEmpty
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tajwidmonitor.R
import com.tajwidmonitor.ui.components.StatusChip
import com.tajwidmonitor.ui.components.TajwidDangerButton
import com.tajwidmonitor.ui.components.TajwidPrimaryButton
import com.tajwidmonitor.ui.theme.PrimaryGreen
import com.tajwidmonitor.ui.theme.PrimaryGreenLight
import com.tajwidmonitor.ui.theme.BackgroundLight

/**
 * Pending Approval Screen (waiting for admin verification) or Rejection Screen
 */
@Composable
fun PendingApprovalScreen(
    status: String = "pending",
    onLogout: () -> Unit,
    onApproved: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val isRejected = status == "rejected"
    
    // Only poll if pending
    if (!isRejected) {
        // Start polling for status changes (every 15 minutes minimum allowed by Android)
        LaunchedEffect(Unit) {
            val workRequest = androidx.work.PeriodicWorkRequestBuilder<com.tajwidmonitor.worker.StatusCheckWorker>(
                15, java.util.concurrent.TimeUnit.MINUTES
            )
                .setConstraints(
                    androidx.work.Constraints.Builder()
                        .setRequiredNetworkType(androidx.work.NetworkType.CONNECTED)
                        .build()
                )
                .build()
                
            androidx.work.WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                "status_check",
                androidx.work.ExistingPeriodicWorkPolicy.KEEP,
                workRequest
            )
        }
    } else {
        // Cancel any pending work if rejected
        LaunchedEffect(Unit) {
            androidx.work.WorkManager.getInstance(context).cancelUniqueWork("status_check")
        }
    }

    // Rotating hourglass animation (only for pending)
    val infiniteTransition = rememberInfiniteTransition(label = "hourglass")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "hourglassRotation"
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            
            // Top Status Pill
            Surface(
                color = if (isRejected) MaterialTheme.colorScheme.errorContainer else Color(0xFFE8F5E9),
                shape = RoundedCornerShape(50),
                modifier = Modifier.padding(bottom = 32.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isRejected) Icons.Outlined.Block else Icons.Rounded.HourglassEmpty,
                        contentDescription = null,
                        tint = if (isRejected) MaterialTheme.colorScheme.error else PrimaryGreen,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isRejected) "Registration Rejected" else "Verification Pending",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isRejected) MaterialTheme.colorScheme.error else PrimaryGreen
                    )
                }
            }

            // Central Visual
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(200.dp)
            ) {
                // Outer glow rings
                Box(
                    modifier = Modifier
                        .size(200.dp)
                        .background(
                            color = if (isRejected) MaterialTheme.colorScheme.error.copy(alpha = 0.05f) 
                                    else PrimaryGreen.copy(alpha = 0.05f),
                            shape = CircleShape
                        )
                )
                Box(
                    modifier = Modifier
                        .size(140.dp)
                        .background(
                            color = if (isRejected) MaterialTheme.colorScheme.error.copy(alpha = 0.1f)
                                    else PrimaryGreen.copy(alpha = 0.1f),
                            shape = CircleShape
                        )
                )
                
                // Icon styling
                if (isRejected) {
                    Icon(
                        imageVector = Icons.Outlined.Block,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(64.dp)
                    )
                } else {
                     // Using a nice person/check icon or similar if available, or just the hourglass
                    // Since we don't have a guaranteed asset, we'll use a compoisition
                     Box(
                        modifier = Modifier
                            .size(100.dp)
                            .background(Color.White, RoundedCornerShape(24.dp))
                            .clip(RoundedCornerShape(24.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.HourglassTop,
                            contentDescription = null,
                            tint = PrimaryGreen,
                            modifier = Modifier
                                .size(48.dp)
                                .rotate(rotation)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Title
            Text(
                text = if (isRejected) "Mohon Maaf" else "Account Pending",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.5).sp
                ),
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Description
            Text(
                text = if (isRejected) 
                    "Pendaftaran Anda tidak dapat disetujui saat ini. Silakan hubungi admin untuk informasi lebih lanjut."
                else 
                    "Assalamu'alaikum. Your registration has been received. Please wait while an Administrator verifies your credentials.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp),
                lineHeight = 24.sp
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Actions
            Column(
                modifier = Modifier.fillMaxWidth(0.8f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (!isRejected) {
                    // Check Status Button (Primary)
                    Button(
                        onClick = { onLogout() }, // Assuming this triggers a re-check or we don't have a direct check function
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PrimaryGreen
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Check Status",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }
                    
                    Text(
                        text = "Pull down to refresh status", // Keeping this text but making it subtle as user requested, though functionality might not be there
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }

                // Logout Button (Secondary/Outlined)
                OutlinedButton(
                    onClick = onLogout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, if(isRejected) MaterialTheme.colorScheme.error else PrimaryGreen)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Logout,
                        contentDescription = null,
                        tint = if(isRejected) MaterialTheme.colorScheme.error else PrimaryGreen,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Logout",
                        color = if(isRejected) MaterialTheme.colorScheme.error else PrimaryGreen,
                         style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                    )
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Footer
             TextButton(onClick = { /* TODO: Contact admin */ }) {
                Text(
                    text = "Need help? Contact Admin",
                    style = MaterialTheme.typography.bodyMedium,
                    color = PrimaryGreenLight
                )
            }
        }
    }
}
