package com.tajwidmonitor.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tajwidmonitor.R
import com.tajwidmonitor.ui.components.*
import androidx.compose.material.icons.outlined.UploadFile

/**
 * Register Screen
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onNavigateBack: () -> Unit,
    onRegisterSuccess: (role: String) -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf("santri") }
    
    val uiState by viewModel.uiState.collectAsState()
    val context = androidx.compose.ui.platform.LocalContext.current
    
    LaunchedEffect(Unit) {
        viewModel.setLoginMode(false)
        viewModel.setSelectedRole(com.tajwidmonitor.data.model.UserRole.SANTRI)
    }

    // Listen for events instead of checking isLoggedIn state directly
    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            if (event is AuthEvent.RegisterSuccess) {
                val user = event.user
                if (user.status != com.tajwidmonitor.data.model.UserStatus.ACTIVE) {
                    onRegisterSuccess("pending")
                } else if (user.role == com.tajwidmonitor.data.model.UserRole.GURU) {
                    onRegisterSuccess("guru")
                } else {
                    onRegisterSuccess("santri")
                }
            }
        }
    }

    var paymentProofUri by remember { mutableStateOf<android.net.Uri?>(null) }
    var certificationUri by remember { mutableStateOf<android.net.Uri?>(null) }
    
    val launcher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia()
    ) { uri: android.net.Uri? ->
        paymentProofUri = uri
    }

    val certificationLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia()
    ) { uri: android.net.Uri? ->
        certificationUri = uri
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            // Title
            Text(
                text = stringResource(R.string.register_title),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onBackground
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Subtitle
            Text(
                text = stringResource(R.string.register_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Role Selector
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.register_role_label),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(start = 12.dp, bottom = 8.dp)
                )
                RoleSelector(
                    selectedRole = selectedRole,
                    onRoleSelected = { selectedRole = it },
                    options = listOf(
                        RoleOption("guru", stringResource(R.string.register_role_guru), null),
                        RoleOption("santri", stringResource(R.string.register_role_santri), null)
                    )
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Payment Info for Santri
            if (selectedRole == "santri") {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Informasi Pembayaran",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Biaya Pendaftaran: Rp 50.000",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "Transfer ke: BCA 1234567890 a.n Mumtaz",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        OutlinedButton(
                            onClick = { 
                                launcher.launch(
                                    androidx.activity.result.PickVisualMediaRequest(
                                        androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia.ImageOnly
                                    )
                                ) 
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Outlined.UploadFile, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text(if (paymentProofUri != null) "Ganti Bukti Bayar" else "Upload Bukti Bayar")
                        }
                        
                        if (paymentProofUri != null) {
                            Text(
                                text = "File selected",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            } else if (selectedRole == "guru") {
                // Certification Info for Guru
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Dokumen Persyaratan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Upload dokumen sah (Sertifikat/KTP)",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        OutlinedButton(
                            onClick = { 
                                certificationLauncher.launch(
                                    androidx.activity.result.PickVisualMediaRequest(
                                        androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia.ImageOnly
                                    )
                                ) 
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Outlined.UploadFile, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text(if (certificationUri != null) "Ganti Dokumen" else "Upload Dokumen")
                        }
                        
                        if (certificationUri != null) {
                            Text(
                                text = "File selected",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
            
            // Full Name Field
            TajwidTextField(
                value = name,
                onValueChange = { name = it },
                label = stringResource(R.string.register_fullname),
                placeholder = "Your full name",
                leadingIcon = Icons.Outlined.Person
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Username Field
            TajwidTextField(
                value = username,
                onValueChange = { username = it },
                label = "Username",
                placeholder = "your_username",
                leadingIcon = Icons.Outlined.AccountCircle
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Phone Field
            var phone by remember { mutableStateOf("") }
            TajwidTextField(
                value = phone,
                onValueChange = { phone = it },
                label = "No. Telp / WhatsApp",
                placeholder = "08123456789",
                leadingIcon = Icons.Default.Phone
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Password Field
            TajwidPasswordField(
                value = password,
                onValueChange = { password = it },
                label = stringResource(R.string.register_password),
                leadingIcon = Icons.Outlined.Lock,
                isError = uiState.error != null,
                errorMessage = null,
                imeAction = ImeAction.Done
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Register Button
            TajwidPrimaryButton(
                text = stringResource(R.string.register_button),
                onClick = {
                    var paymentFile: java.io.File? = null
                    if (selectedRole == "santri" && paymentProofUri != null) {
                         if (paymentProofUri != null) {
                            paymentFile = com.tajwidmonitor.utils.FileUtils.getFileFromUri(context, paymentProofUri!!)
                        }
                    }
                    
                    var certificationFile: java.io.File? = null
                    if (selectedRole == "guru" && certificationUri != null) {
                        if (certificationUri != null) {
                            certificationFile = com.tajwidmonitor.utils.FileUtils.getFileFromUri(context, certificationUri!!)
                        }
                    }
                    
                    val roleEnum = if (selectedRole == "guru") com.tajwidmonitor.data.model.UserRole.GURU 
                                   else com.tajwidmonitor.data.model.UserRole.SANTRI

                    viewModel.register(
                        name = name,
                        username = username,
                        password = password,
                        passwordConfirmation = password,
                        role = roleEnum,
                        phone = phone,
                        paymentProof = paymentFile,
                        certificationDocument = certificationFile
                    )
                },
                loading = uiState.isLoading,
                enabled = name.isNotBlank() && username.isNotBlank() && password.isNotBlank() && phone.isNotBlank()
            )
            
            if (uiState.error != null) {
                Text(
                    text = uiState.error!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Login link
            Text(
                text = buildAnnotatedString {
                    append(stringResource(R.string.register_has_account))
                    append(" ")
                    withStyle(SpanStyle(
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )) {
                        append(stringResource(R.string.register_login))
                    }
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                modifier = Modifier.clickable { onNavigateBack() }
            )
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
