package com.example.ui

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.zIndex
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.data.*
import com.example.viewmodel.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// High-fidelity Neon Tech Theme Color Palette
val SlateDark = Color(0xFF0F172A)
val SlateMedium = Color(0xFF1E293B)
val SlateLight = Color(0xFF334155)
val CyanAccent = Color(0xFF06B6D4) // Neon Teal
val CyanGlow = Color(0xFF22D3EE)
val OrangeDiscount = Color(0xFFF97316)
val GoldStar = Color(0xFFFBBF24)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopApp(viewModel: ShopViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val activeTab by viewModel.activeTab.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateDark)
    ) {
        when (currentScreen) {
            Screen.SPLASH -> SplashScreen(viewModel)
            Screen.MAIN_TABS -> MainTabsScreen(viewModel, activeTab)
            Screen.PRODUCT_DETAILS -> ProductDetailsScreen(viewModel)
            Screen.CHECKOUT -> CheckoutScreen(viewModel)
            Screen.ORDER_TRACKER -> OrderTrackerScreen(viewModel)
            Screen.ORDER_HISTORY -> OrderHistoryScreen(viewModel)
            Screen.ADMIN -> AdminPanelScreen(viewModel)
        }
    }
}

@Composable
fun SplashScreen(viewModel: ShopViewModel) {
    // Simulated Splash and Onboarding Carousel
    var step by remember { mutableStateOf(0) }
    val onboardLines = listOf(
        Pair("Top Precision Electronics", "Find verified, tested specifications charts and premium authentic consumer devices."),
        Pair("Checkout Made Simple", "Secure multiple-step shipping with simulated localized cash or card tokenization."),
        Pair("Smart AI Shopping Companion", "Stumped on product differences? Ask our smart server-side Gemini Assistant instantly!")
    )

    // Trigger slight delay transition sequence
    LaunchedEffect(Unit) {
        while (true) {
            delay(5000)
            step = (step + 1) % 3
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(SlateDark, SlateMedium, Color(0xFF0A0F1D))
                )
            )
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        // Decorative Abstract Mesh Graphics
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(CyanAccent.copy(alpha = 0.12f), Color.Transparent),
                    center = Offset(size.width * 0.8f, size.height * 0.2f),
                    radius = size.width * 0.7f
                )
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(OrangeDiscount.copy(alpha = 0.08f), Color.Transparent),
                    center = Offset(size.width * 0.1f, size.height * 0.8f),
                    radius = size.width * 0.8f
                )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Brand Logo Header
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 48.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(CyanAccent, Color(0xFF0284C7))
                            )
                        )
                        .testTag("splash_logo"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ElectricBolt,
                        contentDescription = "ElectroMart Pro Logo",
                        tint = Color.White,
                        modifier = Modifier.size(54.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "ElectroMart Pro",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    letterSpacing = 1.sp
                )

                Text(
                    text = "THE SPECIFICATIONS PIONEER",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = CyanAccent,
                    letterSpacing = 3.sp
                )
            }

            // Central Dynamic Visual Slider
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                // Feature Line Indicators
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (i in 0..2) {
                        Box(
                            modifier = Modifier
                                .height(6.dp)
                                .width(if (step == i) 24.dp else 6.dp)
                                .clip(CircleShape)
                                .background(if (step == i) CyanAccent else SlateLight)
                                .clickable { step = i }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Crossfade(targetState = step, label = "OnboardStep") { currentStep ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = onboardLines[currentStep].first,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = onboardLines[currentStep].second,
                            fontSize = 14.sp,
                            color = Color.LightGray,
                            textAlign = TextAlign.Center,
                            lineHeight = 22.sp
                        )
                    }
                }
            }

            // CTAs at bottom
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = { viewModel.selectTab(ActiveTab.HOME) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("get_started_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CyanAccent,
                        contentColor = SlateDark
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "GET STARTED",
                        fontWeight = FontWeight.Black,
                        fontSize = 14.sp,
                        letterSpacing = 1.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Ver 1.0.2 • Powered by Gemini AI",
                    fontSize = 11.sp,
                    color = SlateLight
                )
            }
        }
    }
}

@Composable
fun MainTabsScreen(viewModel: ShopViewModel, activeTab: ActiveTab) {
    val cart by viewModel.cart.collectAsState()
    val showLeftDrawer by viewModel.showLeftDrawer.collectAsState()
    
    val isLoggedIn by viewModel.isLoggedIn.collectAsState()
    val loggedInUserName by viewModel.loggedInUserName.collectAsState()
    val loggedInUserContact by viewModel.loggedInUserContact.collectAsState()
    val userRole by viewModel.userRole.collectAsState()
    val otpStage by viewModel.otpStage.collectAsState()

    val context = androidx.compose.ui.platform.LocalContext.current
    var registerName by remember { mutableStateOf("") }
    var registerContact by remember { mutableStateOf("") }
    var userPassword by remember { mutableStateOf("") }
    var isUserPasswordVisible by remember { mutableStateOf(false) }
    var enteredOtp by remember { mutableStateOf("") }
    var formFeedbackMessage by remember { mutableStateOf("") }
    var isSignUpMode by remember { mutableStateOf(false) }
    var isAdminAuthTab by remember { mutableStateOf(false) }
    var adminEmail by remember { mutableStateOf("") }
    var adminPassword by remember { mutableStateOf("") }
    var isAdminPasswordVisible by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        // Core Layout
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = SlateDark,
            bottomBar = {
                NavigationBar(
                    containerColor = SlateMedium,
                    tonalElevation = 8.dp,
                    modifier = Modifier.navigationBarsPadding()
                ) {
                    val tabs = listOf(
                        Triple(ActiveTab.HOME, Icons.Default.Home, "Home"),
                        Triple(ActiveTab.CATEGORIES, Icons.Default.Search, "Explore"),
                        Triple(ActiveTab.CART, Icons.Default.ShoppingCart, "Cart"),
                        Triple(ActiveTab.WISHLIST, Icons.Default.Favorite, "Wishlist"),
                        Triple(ActiveTab.ASSISTANT, Icons.Default.Chat, "Smart Chat")
                    )

                    tabs.forEach { (tab, icon, title) ->
                        val isSelected = activeTab == tab
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { viewModel.selectTab(tab) },
                            icon = {
                                Box {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = title,
                                        tint = if (isSelected) CyanAccent else Color.White.copy(alpha = 0.6f)
                                    )
                                    // Cart Badge
                                    if (tab == ActiveTab.CART && cart.isNotEmpty()) {
                                        Box(
                                            modifier = Modifier
                                                .size(16.dp)
                                                .align(Alignment.TopEnd)
                                                .offset(x = 6.dp, y = (-4).dp)
                                                .clip(CircleShape)
                                                .background(OrangeDiscount),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = cart.sumOf { it.quantity }.toString(),
                                                color = Color.White,
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Black
                                            )
                                        }
                                    }
                                    // AI pulse indicator
                                    if (tab == ActiveTab.ASSISTANT) {
                                        Box(
                                            modifier = Modifier
                                                .size(6.dp)
                                                .align(Alignment.TopEnd)
                                                .clip(CircleShape)
                                                .background(CyanAccent)
                                        )
                                    }
                                }
                            },
                            label = {
                                Text(
                                    text = title,
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) CyanAccent else Color.White.copy(alpha = 0.6f)
                                )
                            }
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                when (activeTab) {
                    ActiveTab.HOME -> HomeScreen(viewModel)
                    ActiveTab.CATEGORIES -> ExploreScreen(viewModel)
                    ActiveTab.CART -> CartScreen(viewModel)
                    ActiveTab.WISHLIST -> WishlistScreen(viewModel)
                    ActiveTab.ASSISTANT -> AIControlAssistantScreen(viewModel)
                }
            }
        }

        // Drawer Scrim Dim
        if (showLeftDrawer) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.75f))
                    .clickable { viewModel.toggleLeftDrawer(false) }
                    .zIndex(99f)
            )
        }

        // Animated Sliding Left Side Drawer Column
        AnimatedVisibility(
            visible = showLeftDrawer,
            enter = slideInHorizontally(initialOffsetX = { -it }) + fadeIn(),
            exit = slideOutHorizontally(targetOffsetX = { -it }) + fadeOut(),
            modifier = Modifier
                .fillMaxHeight()
                .width(320.dp)
                .background(SlateMedium)
                .drawBehind {
                    drawLine(
                        color = CyanAccent,
                        start = Offset(size.width, 0f),
                        end = Offset(size.width, size.height),
                        strokeWidth = 2.dp.toPx()
                    )
                }
                .align(Alignment.CenterStart)
                .zIndex(100f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header of Drawer Sidebar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "ACCOUNT CENTRAL",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Black,
                        color = CyanAccent
                    )
                    IconButton(
                        onClick = { viewModel.toggleLeftDrawer(false) }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close Account Central Control",
                            tint = Color.LightGray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                if (!isLoggedIn) {
                    // TAB SELECTION FOR USER (OTP) vs ADMIN (PASSWORD)
                    if (otpStage == 0) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(30.dp))
                                .background(SlateLight)
                                .padding(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = {
                                    isAdminAuthTab = false
                                    formFeedbackMessage = ""
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (!isAdminAuthTab) CyanAccent else Color.Transparent,
                                    contentColor = if (!isAdminAuthTab) SlateDark else Color.LightGray
                                ),
                                shape = RoundedCornerShape(30.dp),
                                modifier = Modifier.weight(1f).height(36.dp),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text("User Access (OTP)", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = {
                                    isAdminAuthTab = true
                                    formFeedbackMessage = ""
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isAdminAuthTab) CyanAccent else Color.Transparent,
                                    contentColor = if (isAdminAuthTab) SlateDark else Color.LightGray
                                ),
                                shape = RoundedCornerShape(30.dp),
                                modifier = Modifier.weight(1f).height(36.dp),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text("Admin Secure Key", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                    }

                    if (!isAdminAuthTab) {
                        // === USER LOG IN / REGISTER VIEW (PASSWORD BASED) ===
                        val headerText = if (isSignUpMode) "REGISTER / SIGN UP" else "SIGN IN SECURELY"
                        
                        Text(
                            text = headerText,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isSignUpMode) "Enter your name, contact, and choose a secure password to register."
                            else "Enter your email or phone number and password to sign in.",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        if (isSignUpMode) {
                            // Registration Style (Full Name Field is visible)
                            Text(
                                text = "Full Name",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedTextField(
                                value = registerName,
                                onValueChange = { registerName = it },
                                placeholder = { Text("e.g. Rahul Mehta", color = Color.Gray, fontSize = 13.sp) },
                                singleLine = true,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedContainerColor = SlateDark,
                                    unfocusedContainerColor = SlateDark,
                                    focusedBorderColor = CyanAccent,
                                    unfocusedBorderColor = SlateLight
                                ),
                                modifier = Modifier.fillMaxWidth().testTag("auth_name_input")
                            )

                            Spacer(modifier = Modifier.height(16.dp))
                        }

                        Text(
                            text = "Email or Mobile Number",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = registerContact,
                            onValueChange = { registerContact = it },
                            placeholder = { Text("e.g. user@example.com / 9876543210", color = Color.Gray, fontSize = 13.sp) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedContainerColor = SlateDark,
                                    unfocusedContainerColor = SlateDark,
                                    focusedBorderColor = CyanAccent,
                                    unfocusedBorderColor = SlateLight
                            ),
                            modifier = Modifier.fillMaxWidth().testTag("auth_contact_input")
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Security Password",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = userPassword,
                            onValueChange = { userPassword = it },
                            placeholder = { Text(if (isSignUpMode) "Choose a password" else "Enter your password", color = Color.Gray, fontSize = 13.sp) },
                            singleLine = true,
                            visualTransformation = if (isUserPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            trailingIcon = {
                                IconButton(onClick = { isUserPasswordVisible = !isUserPasswordVisible }) {
                                    Icon(
                                        imageVector = if (isUserPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                        contentDescription = "Toggle password visibility",
                                        tint = Color.Gray
                                    )
                                }
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedContainerColor = SlateDark,
                                unfocusedContainerColor = SlateDark,
                                focusedBorderColor = CyanAccent,
                                unfocusedBorderColor = SlateLight
                            ),
                            modifier = Modifier.fillMaxWidth().testTag("auth_password_input")
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Responsive Switch Link
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isSignUpMode) "Already have an account? " else "Don't have an account? ",
                                color = Color.LightGray,
                                fontSize = 12.sp
                            )
                            Text(
                                text = if (isSignUpMode) "Sign In here" else "Register here",
                                color = CyanGlow,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                textDecoration = TextDecoration.Underline,
                                modifier = Modifier.clickable {
                                    isSignUpMode = !isSignUpMode
                                    formFeedbackMessage = ""
                                }
                            )
                        }

                        // Sandbox tip for standard user credentials when in sign in mode
                        if (!isSignUpMode) {
                            Spacer(modifier = Modifier.height(16.dp))
                            Card(
                                colors = CardDefaults.cardColors(containerColor = SlateDark),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "⚡ Sandboxed User Account:\nID: user@example.com\nPW: user123",
                                        color = CyanAccent.copy(alpha = 0.85f),
                                        fontSize = 11.sp,
                                        lineHeight = 16.sp
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        if (formFeedbackMessage.isNotEmpty()) {
                            Text(
                                text = formFeedbackMessage,
                                color = OrangeDiscount,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(bottom = 12.dp)
                            )
                        }

                        Button(
                            onClick = {
                                if (registerContact.isBlank()) {
                                    formFeedbackMessage = "Please fill in email or mobile number."
                                } else if (userPassword.isBlank()) {
                                    formFeedbackMessage = "Please enter your password."
                                } else if (isSignUpMode && registerName.isBlank()) {
                                    formFeedbackMessage = "Please fill in your full name to register."
                                } else {
                                    if (isSignUpMode) {
                                        val success = viewModel.registerNewUser(registerName, registerContact, userPassword)
                                        if (success) {
                                            formFeedbackMessage = "Registration successful! You can now log in."
                                            isSignUpMode = false // Switch to sign in mode!
                                            userPassword = "" //clear
                                        } else {
                                            formFeedbackMessage = "Account with this email/mobile already exists."
                                        }
                                    } else {
                                        val success = viewModel.loginUserWithPassword(registerContact, userPassword)
                                        if (success) {
                                            formFeedbackMessage = ""
                                            viewModel.toggleLeftDrawer(false)
                                        } else {
                                            formFeedbackMessage = "Incorrect email/mobile or password combination."
                                        }
                                    }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("user_submit_button")
                        ) {
                            Text(
                                text = if (isSignUpMode) "REGISTER ACCOUNT" else "CONFIRM SIGN IN", 
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        // === ADMIN SECURE PASSWORD LOG IN VIEW ===
                        Text(
                            text = "SECURE ADMIN PORTAL",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "A password-locked administrator console to access products, inventory, and order systems.",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "Admin Email",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = adminEmail,
                            onValueChange = { adminEmail = it },
                            placeholder = { Text("admin@electromart.com", color = Color.Gray, fontSize = 13.sp) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedContainerColor = SlateDark,
                                unfocusedContainerColor = SlateDark,
                                focusedBorderColor = CyanAccent,
                                unfocusedBorderColor = SlateLight
                            ),
                            modifier = Modifier.fillMaxWidth().testTag("admin_email_input")
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Secret Password",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = adminPassword,
                            onValueChange = { adminPassword = it },
                            placeholder = { Text("Enter admin password", color = Color.Gray, fontSize = 13.sp) },
                            singleLine = true,
                            visualTransformation = if (isAdminPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            trailingIcon = {
                                IconButton(onClick = { isAdminPasswordVisible = !isAdminPasswordVisible }) {
                                    Icon(
                                        imageVector = if (isAdminPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                        contentDescription = "Toggle password visibility",
                                        tint = Color.Gray
                                    )
                                }
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedContainerColor = SlateDark,
                                unfocusedContainerColor = SlateDark,
                                focusedBorderColor = CyanAccent,
                                unfocusedBorderColor = SlateLight
                            ),
                            modifier = Modifier.fillMaxWidth().testTag("admin_password_input")
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Admin Credentials disclosure strictly for sandbox testing
                        Card(
                            colors = CardDefaults.cardColors(containerColor = SlateDark),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "🔑 Sandboxed Admin Credentials:\nID: admin@electromart.com\nPW: admin123",
                                    color = CyanAccent.copy(alpha = 0.85f),
                                    fontSize = 11.sp,
                                    lineHeight = 16.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        if (formFeedbackMessage.isNotEmpty()) {
                            Text(
                                text = formFeedbackMessage,
                                color = OrangeDiscount,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(bottom = 12.dp)
                            )
                        }

                        Button(
                            onClick = {
                                if (adminEmail.isBlank()) {
                                    formFeedbackMessage = "Please enter your administrator email."
                                } else if (adminPassword.isBlank()) {
                                    formFeedbackMessage = "Please enter your security protection password."
                                } else {
                                    val verified = viewModel.loginAdminWithPassword(adminEmail, adminPassword)
                                    if (verified) {
                                        formFeedbackMessage = ""
                                        viewModel.toggleLeftDrawer(false)
                                    } else {
                                        formFeedbackMessage = "Access Denied: Incorrect secret password/email combo."
                                    }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("admin_signin_button")
                        ) {
                            Text("ADMIN SECURE SIGN IN", fontWeight = FontWeight.Bold)
                        }
                    }
                } else {
                    // USER LOGGED IN VIEW
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(CyanAccent.copy(alpha = 0.15f))
                            .border(2.dp, CyanAccent, CircleShape)
                            .align(Alignment.CenterHorizontally),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = loggedInUserName.take(2).uppercase().let { if (it.isBlank()) "G" else it },
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = CyanGlow
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "WELCOME BACK",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = CyanAccent,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                    Text(
                        text = loggedInUserName.let { if (it.isBlank()) "Valued Guest" else it },
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                    Text(
                        text = loggedInUserContact,
                        fontSize = 13.sp,
                        color = Color.Gray,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )

                    Spacer(modifier = Modifier.height(24.dp))
                    Divider(color = SlateLight)
                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "ACCOUNT INFRASTRUCTURE",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.LightGray
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Current Privilege Level", color = Color.Gray, fontSize = 13.sp)
                        Text(
                            text = userRole.uppercase(),
                            color = if (userRole == "admin") CyanAccent else Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }

                    if (userRole == "admin") {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = SlateDark),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = "🔓 Unlocked Admin Panel",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CyanAccent
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "You are currently running with local administrator capabilities. Tap settings panel on Top Right of Main Dashboard to configure deliveries, view lists, and inject custom products.",
                                    fontSize = 11.sp,
                                    color = Color.LightGray
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Button(
                                    onClick = {
                                        viewModel.toggleLeftDrawer(false)
                                        viewModel.navigateTo(Screen.ADMIN)
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = SlateLight, contentColor = Color.White),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Open Admin Console", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Button(
                        onClick = {
                            viewModel.logout()
                            formFeedbackMessage = ""
                            registerName = ""
                            registerContact = ""
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = OrangeDiscount, contentColor = Color.White),
                        modifier = Modifier.fillMaxWidth().height(48.dp).padding(top = 16.dp).testTag("logout_button")
                    ) {
                        Text("LOG OUT SECURE SESSION", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(viewModel: ShopViewModel) {
    val searchVal by viewModel.searchQuery.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val products by viewModel.products.collectAsState()
    val isLoggedIn by viewModel.isLoggedIn.collectAsState()
    val loggedInUserName by viewModel.loggedInUserName.collectAsState()
    val userRole by viewModel.userRole.collectAsState()
    val selectedCat by viewModel.selectedCategory.collectAsState()

    var showQuickAlert by remember { mutableStateOf(false) }

    // Display a dynamic simulated Countdown Timer for Flash Sale
    var totalSecondsLeft by remember { mutableStateOf(2 * 3600 + 14 * 60 + 55) }
    LaunchedEffect(Unit) {
        while (totalSecondsLeft > 0) {
            delay(1000)
            totalSecondsLeft--
        }
    }

    val hours = totalSecondsLeft / 3600
    val minutes = (totalSecondsLeft % 3600) / 60
    val seconds = totalSecondsLeft % 60
    val timerText = String.format("%02dh : %02dm : %02ds", hours, minutes, seconds)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateDark),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Top Location and Branding Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Hamburger Menu Button
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(SlateMedium)
                            .clickable { viewModel.toggleLeftDrawer(true) }
                            .testTag("hamburger_menu_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Main Sidebar Cabinet",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Pin Location",
                                tint = CyanAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${if (isLoggedIn) loggedInUserName else "Guest (Tap Menu)"} • Mumbai",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.LightGray
                            )
                        }
                        Text(
                            text = "ElectroMart Pro",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }
                }

                // Header Action Buttons
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (userRole == "admin") {
                        // Admin Console Trigger Button
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(CyanAccent.copy(alpha = 0.15f))
                                .border(1.dp, CyanAccent, RoundedCornerShape(12.dp))
                                .clickable { viewModel.navigateTo(Screen.ADMIN) }
                                .testTag("admin_panel_button"),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Admin Console Panel",
                                tint = CyanAccent,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    // Alert notification bell
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(SlateMedium)
                            .clickable { showQuickAlert = true }
                            .testTag("notification_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Alert notifications",
                            tint = Color.White
                        )
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .align(Alignment.TopEnd)
                                .offset(x = (-8).dp, y = 8.dp)
                                .clip(CircleShape)
                                .background(CyanAccent)
                        )
                    }
                }
            }
        }

        // Quick Alert Notification Box Prompt
        if (showQuickAlert) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = SlateMedium),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Celebration, "Sale Alert", tint = CyanAccent)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("New Live Promo!", fontWeight = FontWeight.Bold, color = Color.White)
                            }
                            IconButton(onClick = { showQuickAlert = false }) {
                                Icon(Icons.Default.Close, "Dismiss alert", tint = Color.LightGray)
                            }
                        }
                        Text(
                            "Get an additional 20% flat discount on all premium laptops, móviles and appliances with code 'ELECTRO20'. Apply during cart checkout!",
                            fontSize = 13.sp,
                            color = Color.LightGray,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }

        // Search Bar Widget
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
            ) {
                OutlinedTextField(
                    value = searchVal,
                    onValueChange = {
                        viewModel.updateSearchQuery(it)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_search_bar"),
                    placeholder = {
                        Text(
                            text = "Search over 1,500+ electronic specs...",
                            color = Color.White.copy(alpha = 0.4f),
                            fontSize = 13.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = CyanAccent
                        )
                    },
                    trailingIcon = {
                        IconButton(onClick = { viewModel.updateSearchQuery("AeroBook") }) {
                            Icon(
                                imageVector = Icons.Default.Mic,
                                contentDescription = "Voice prompt search",
                                tint = Color.LightGray
                            )
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SlateMedium,
                        unfocusedContainerColor = SlateMedium,
                        focusedBorderColor = CyanAccent,
                        unfocusedBorderColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(16.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = {
                        viewModel.selectTab(ActiveTab.CATEGORIES)
                    }),
                    singleLine = true
                )
            }
        }

        // Mid-Year Flash Sale Promo Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFF0F172A), SlateMedium, Color(0xFF0369A1))
                            )
                        ),
                    contentAlignment = Alignment.CenterStart
                ) {
                    // Geometric circle accent in background
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(CyanAccent.copy(alpha = 0.15f), Color.Transparent),
                                radius = size.width * 0.4f
                            ),
                            center = Offset(size.width * 0.9f, size.height * 0.5f)
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(OrangeDiscount)
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "FLASH SALE LIVE",
                                    color = Color.White,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 1.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "MID-YEAR TECH SALE",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Flat 20% Off! Use: ELECTRO20",
                                color = CyanGlow,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.HourglassEmpty,
                                    "Timer icon",
                                    tint = OrangeDiscount,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = timerText,
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }

                        // Circular lightning illustration
                        Box(
                            modifier = Modifier
                                .size(70.dp)
                                .clip(CircleShape)
                                .background(CyanAccent.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.ElectricBolt,
                                contentDescription = "Flash Bolt Light",
                                tint = CyanAccent,
                                modifier = Modifier.size(44.dp)
                            )
                        }
                    }
                }
            }
        }

        // Category Horizontal Strip Icons Section
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Top Categories",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(start = 20.dp, top = 8.dp, bottom = 12.dp)
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(categories) { cat ->
                        val isSelected = selectedCat == cat.id
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable {
                                if (isSelected) {
                                    viewModel.selectCategory("all")
                                } else {
                                    viewModel.selectCategory(cat.id)
                                }
                            }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (isSelected) CyanAccent else SlateMedium)
                                    .border(1.5.dp, if (isSelected) Color.White else Color.Transparent, RoundedCornerShape(16.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = getCategoryIconVector(cat.iconName),
                                    contentDescription = cat.name,
                                    tint = if (isSelected) SlateDark else CyanAccent,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = cat.name,
                                color = if (isSelected) Color.White else Color.LightGray,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        if (selectedCat != null && selectedCat != "all") {
            val categoryProducts = products.filter { it.categoryId == selectedCat }
            val catName = categories.find { it.id == selectedCat }?.name ?: "Category"
            
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$catName Products",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Reset",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = CyanAccent,
                        modifier = Modifier.clickable {
                            viewModel.selectCategory("all")
                        }
                    )
                }
            }
            
            if (categoryProducts.isEmpty()) {
                item {
                    Text(
                        text = "No products found in this category.",
                        color = Color.Gray,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                    )
                }
            } else {
                val chunked = categoryProducts.chunked(2)
                items(chunked) { rowProducts ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        for (prod in rowProducts) {
                            Box(modifier = Modifier.weight(1f)) {
                                CompactProductCard(
                                    product = prod,
                                    isFav = viewModel.isWishlisted(prod.id),
                                    onFavToggle = { viewModel.toggleWishlist(prod.id) },
                                    onClick = { viewModel.openProductDetails(prod) },
                                    onAddToCart = {
                                        viewModel.addToCart(prod, prod.variants.firstOrNull())
                                    }
                                )
                            }
                        }
                        if (rowProducts.size < 2) {
                            Box(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        } else {
            // weekly Featured Horizontal Grid List
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 20.dp, end = 20.dp, bottom = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Weekly Featured Hot Tech",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "View All",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = CyanAccent,
                            modifier = Modifier.clickable {
                                viewModel.selectCategory("all")
                                viewModel.selectTab(ActiveTab.CATEGORIES)
                            }
                        )
                    }

                    val featured = products.filter { it.isFeatured }
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(featured) { prod ->
                            CompactProductCard(
                                product = prod,
                                isFav = viewModel.isWishlisted(prod.id),
                                onFavToggle = { viewModel.toggleWishlist(prod.id) },
                                onClick = { viewModel.openProductDetails(prod) },
                                onAddToCart = {
                                    viewModel.addToCart(prod, prod.variants.firstOrNull())
                                }
                            )
                        }
                    }
                }
            }

            // Best Sellers List Section
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp)
                ) {
                    Text(
                        text = "Best Selling Devices",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(start = 20.dp, bottom = 12.dp)
                    )

                    val bestSellers = products.filter { it.isBestSeller }
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(bestSellers) { prod ->
                            CompactProductCard(
                                product = prod,
                                isFav = viewModel.isWishlisted(prod.id),
                                onFavToggle = { viewModel.toggleWishlist(prod.id) },
                                onClick = { viewModel.openProductDetails(prod) },
                                onAddToCart = {
                                    viewModel.addToCart(prod, prod.variants.firstOrNull())
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ExploreScreen(viewModel: ShopViewModel) {
    val searchVal by viewModel.searchQuery.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val selectedCat by viewModel.selectedCategory.collectAsState()
    val sortBy by viewModel.sortBy.collectAsState()
    val minPrice by viewModel.selectedMinPrice.collectAsState()
    val maxPrice by viewModel.selectedMaxPrice.collectAsState()

    var showFilters by remember { mutableStateOf(false) }

    val filteredProducts = viewModel.getFilteredProducts()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateDark),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Branding Banner Header
        item {
            Text(
                text = "Explore Technology",
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                modifier = Modifier.padding(start = 20.dp, top = 20.dp, bottom = 4.dp)
            )
            Text(
                text = "Filter or search specs precisely.",
                fontSize = 12.sp,
                color = Color.LightGray,
                modifier = Modifier.padding(start = 20.dp, bottom = 16.dp)
            )
        }

        // Search Bar in Explore
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                OutlinedTextField(
                    value = searchVal,
                    onValueChange = { viewModel.updateSearchQuery(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("explore_search_bar"),
                    placeholder = {
                        Text(
                            "Type specifications (e.g. OLED, 32GB)...",
                            color = Color.White.copy(alpha = 0.4f),
                            fontSize = 13.sp
                        )
                    },
                    leadingIcon = {
                        Icon(Icons.Default.FilterList, "Search options", tint = CyanAccent)
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SlateMedium,
                        unfocusedContainerColor = SlateMedium,
                        focusedBorderColor = CyanAccent,
                        unfocusedBorderColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true
                )
            }
        }

        // Collapsible Advanced Filter Settings Trigger
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${filteredProducts.size} Tech Devices Found",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.LightGray
                )

                Button(
                    onClick = { showFilters = !showFilters },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (showFilters) CyanAccent else SlateMedium,
                        contentColor = if (showFilters) SlateDark else Color.White
                    ),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier.testTag("filter_toggle_button")
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = "Tune filters",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (showFilters) "Close Filters" else "Refine Specs", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Collagen Advanced Filter Panel State Drawer
        if (showFilters) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, bottom = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = SlateMedium),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("SORT BY", fontSize = 11.sp, fontWeight = FontWeight.Black, color = CyanAccent)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            val sorts = listOf("Recommended", "Low-High", "High-Low", "Ratings")
                            sorts.forEach { type ->
                                val active = sortBy == type
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (active) CyanAccent else SlateLight)
                                        .clickable { viewModel.updateSortingType(type) }
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = type,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (active) SlateDark else Color.White
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            "BUDGET CAP (₹${minPrice.toInt()} - ₹${maxPrice.toInt()})",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = CyanAccent
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        RangeSlider(
                            value = minPrice..maxPrice,
                            onValueChange = { range ->
                                viewModel.updatePriceFilter(range.start, range.endInclusive)
                            },
                            valueRange = 0f..3000f,
                            steps = 29,
                            colors = SliderDefaults.colors(
                                activeTrackColor = CyanAccent,
                                inactiveTrackColor = SlateLight,
                                thumbColor = CyanAccent
                            )
                        )

                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("₹0 Min", fontSize = 11.sp, color = Color.Gray)
                            Text("₹3000+ Max", fontSize = 11.sp, color = Color.Gray)
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Reset button
                        Button(
                            onClick = {
                                viewModel.updatePriceFilter(0f, 3000f)
                                viewModel.updateSortingType("Recommended")
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SlateLight),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Reset Parameters", color = Color.White, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // Horizontal Categories filter row pills
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                // All Chip
                val isAllSelected = selectedCat == "all" || selectedCat == null
                item {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isAllSelected) CyanAccent else SlateMedium)
                            .clickable { viewModel.selectCategory("all") }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            "All Tech",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = if (isAllSelected) SlateDark else Color.White
                        )
                    }
                }

                items(categories) { cat ->
                    val isCatSelected = selectedCat == cat.id
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isCatSelected) CyanAccent else SlateMedium)
                            .clickable { viewModel.selectCategory(cat.id) }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            cat.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = if (isCatSelected) SlateDark else Color.White
                        )
                    }
                }
            }
        }

        // Grid listing of Products
        if (filteredProducts.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 48.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.SearchOff,
                        contentDescription = "No products match specifications filter",
                        tint = SlateLight,
                        modifier = Modifier.size(72.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "No Specifications Match",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        "Try adjusting the budget dial or clearing the search bar.",
                        fontSize = 13.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 4.dp)
                    )
                }
            }
        } else {
            // Lazy vertical items emulation in standard LazyColumn rows for maximum performance & zero scroll clipping
            val chunked = filteredProducts.chunked(2)
            items(chunked) { rowProducts ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    for (prod in rowProducts) {
                        Box(modifier = Modifier.weight(1f)) {
                            CompactProductCard(
                                product = prod,
                                isFav = viewModel.isWishlisted(prod.id),
                                onFavToggle = { viewModel.toggleWishlist(prod.id) },
                                onClick = { viewModel.openProductDetails(prod) },
                                onAddToCart = {
                                    viewModel.addToCart(prod, prod.variants.firstOrNull())
                                }
                            )
                        }
                    }
                    if (rowProducts.size < 2) {
                        Box(modifier = Modifier.weight(1f)) // spacer
                    }
                }
            }
        }
    }
}

@Composable
fun ProductDetailsScreen(viewModel: ShopViewModel) {
    val product by viewModel.selectedProduct.collectAsState()
    val activeVariant by viewModel.selectedVariant.collectAsState()

    var qty by remember { mutableStateOf(1) }
    var currentCarouselImgIdx by remember { mutableStateOf(0) }

    if (product == null) return
    val prod = product!!

    Scaffold(
        containerColor = SlateDark,
        bottomBar = {
            // Floating CTAs in safe navigation area
            Surface(
                color = SlateMedium,
                tonalElevation = 16.dp,
                modifier = Modifier.navigationBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            viewModel.addToCart(prod, activeVariant, qty)
                            viewModel.selectTab(ActiveTab.CART)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.5.dp, CyanAccent)
                    ) {
                        Text("ADD TO CART", color = CyanAccent, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = {
                            viewModel.addToCart(prod, activeVariant, qty)
                            viewModel.navigateTo(Screen.CHECKOUT)
                        },
                        modifier = Modifier
                            .weight(1.2f)
                            .height(54.dp)
                            .testTag("buy_now_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("BUY NOW SECURE", fontWeight = FontWeight.Black)
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(SlateDark)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            // Header Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { viewModel.navigateBack() },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(SlateMedium)
                        .testTag("details_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back icon", tint = Color.White)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    val isFav = viewModel.isWishlisted(prod.id)
                    IconButton(
                        onClick = { viewModel.toggleWishlist(prod.id) },
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(SlateMedium)
                    ) {
                        Icon(
                            imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite this e-commerce product",
                            tint = if (isFav) Color.Red else Color.White
                        )
                    }
                    IconButton(
                        onClick = { /* Share simulation */ },
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(SlateMedium)
                    ) {
                        Icon(Icons.Default.Share, "Share details", tint = Color.White)
                    }
                }
            }

            // Products Details Swipe Gallery Page
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp),
                contentAlignment = Alignment.Center
            ) {
                // Display current gallery page image loaded asynchronously, with fallback gradient
                val currentImgUrl = prod.imageUrls.getOrNull(currentCarouselImgIdx)
                Card(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.5.dp, SlateLight)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = rememberAsyncImagePainter(model = currentImgUrl),
                            contentDescription = prod.name,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        // Gradient Overlay
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.5f))
                                    )
                                )
                        )
                    }
                }

                // Left and Right manual gallery arrows
                if (prod.imageUrls.size > 1) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 32.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = {
                                val size = prod.imageUrls.size
                                currentCarouselImgIdx = (currentCarouselImgIdx - 1 + size) % size
                            },
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.6f))
                                .size(36.dp)
                        ) {
                            Icon(Icons.Default.KeyboardArrowLeft, "Previous Image", tint = Color.White)
                        }

                        IconButton(
                            onClick = {
                                val size = prod.imageUrls.size
                                currentCarouselImgIdx = (currentCarouselImgIdx + 1) % size
                            },
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.6f))
                                .size(36.dp)
                        ) {
                            Icon(Icons.Default.KeyboardArrowRight, "Next Image", tint = Color.White)
                        }
                    }
                }
            }

            // Carousel Indicators Dots
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                prod.imageUrls.forEachIndexed { i, _ ->
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(if (currentCarouselImgIdx == i) CyanAccent else SlateLight)
                            .padding(horizontal = 4.dp)
                    )
                }
            }

            // Product Context Info
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = prod.brandName,
                        color = CyanAccent,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp
                    )

                    // Stock indicators
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                if (prod.stockQuantity > 10) CyanAccent.copy(alpha = 0.15f) else OrangeDiscount.copy(alpha = 0.15f)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = if (prod.stockQuantity > 10) "In Stock (${prod.stockQuantity})" else "Low Stock (${prod.stockQuantity} left!)",
                            color = if (prod.stockQuantity > 10) CyanGlow else OrangeDiscount,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = prod.name,
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Ratings Badge row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(Icons.Default.Star, "Rating star", tint = GoldStar, modifier = Modifier.size(16.dp))
                    Text(
                        text = String.format("%.1f", prod.rating),
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "(${prod.reviews.size} verified buyer reviews)",
                        color = Color.Gray,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Price line displays
                val activePrice = prod.salePrice + (activeVariant?.priceDelta ?: 0.0)
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "₹${activePrice.toInt()}",
                        color = CyanGlow,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        text = "₹${prod.regularPrice.toInt()}",
                        color = Color.Gray,
                        fontSize = 20.sp,
                        textDecoration = TextDecoration.LineThrough,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Box(
                        modifier = Modifier
                            .padding(bottom = 4.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(OrangeDiscount)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "${prod.discountPercent}% OFF",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Divider(color = SlateLight)
                Spacer(modifier = Modifier.height(16.dp))

                // Variant selection
                if (prod.variants.isNotEmpty()) {
                    Text(
                        text = "SELECT VARIANT CONFIG",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.Gray,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        prod.variants.forEach { variant ->
                            val isSelected = activeVariant?.id == variant.id
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isSelected) CyanAccent else SlateMedium)
                                    .border(
                                        width = 1.5.dp,
                                        color = if (isSelected) CyanGlow else Color.Transparent,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable { viewModel.setSelectedVariant(variant) }
                                    .padding(10.dp)
                            ) {
                                Column {
                                    Text(
                                        text = variant.name,
                                        color = if (isSelected) SlateDark else Color.White,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    if (variant.priceDelta != 0.0) {
                                        Text(
                                            text = if (variant.priceDelta > 0) "+$${variant.priceDelta.toInt()}" else "-$${
                                                kotlin.math.abs(
                                                    variant.priceDelta
                                                ).toInt()
                                            }",
                                            color = if (isSelected) SlateDark else CyanGlow,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Quantity selector
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "QUANTITY",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.Gray
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        IconButton(
                            onClick = { if (qty > 1) qty-- },
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(SlateMedium)
                        ) {
                            Icon(Icons.Default.Remove, "Sub quantity", tint = Color.White)
                        }

                        Text(
                            text = qty.toString(),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )

                        IconButton(
                            onClick = { qty++ },
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(SlateMedium)
                        ) {
                            Icon(Icons.Default.Add, "Add quantity", tint = Color.White)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Divider(color = SlateLight)
                Spacer(modifier = Modifier.height(16.dp))

                // Short Description
                Text(
                    text = "SPECIFICATIONS REVIEW",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    color = CyanAccent,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = prod.description,
                    color = Color.LightGray,
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Bullet highlights list
                prod.highlights.forEach { tag ->
                    Row(
                        modifier = Modifier.padding(vertical = 4.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            Icons.Default.CheckCircle,
                            "Check icon",
                            tint = CyanAccent,
                            modifier = Modifier
                                .size(16.dp)
                                .offset(y = 2.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(tag, color = Color.LightGray, fontSize = 13.sp, lineHeight = 18.sp)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Divider(color = SlateLight)
                Spacer(modifier = Modifier.height(16.dp))

                // Full specifications key-value table
                Text(
                    text = "TECHNICAL SPECIFICATION SHEET",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    color = CyanAccent,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = SlateMedium),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        prod.specs.forEachIndexed { idx, spec ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = spec.key,
                                    color = Color.Gray,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = spec.value,
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1.8f)
                                )
                            }
                            if (idx < prod.specs.size - 1) {
                                Divider(color = SlateLight)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Divider(color = SlateLight)
                Spacer(modifier = Modifier.height(16.dp))

                // Customer reviews section
                Text(
                    text = "CUSTOMER REVIEWS & STREAKS",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    color = CyanAccent,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(12.dp))

                // Reviews layout
                prod.reviews.forEach { rev ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        colors = CardDefaults.cardColors(containerColor = SlateMedium),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(rev.author, fontWeight = FontWeight.Bold, color = Color.White)
                                Row(horizontalArrangement = Arrangement.spacedBy(2.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.VerifiedUser, "verified buyer", tint = CyanAccent, modifier = Modifier.size(14.dp))
                                    Text("Verified Buyer", fontSize = 10.sp, color = CyanAccent, fontWeight = FontWeight.Bold)
                                }
                            }

                            Row(
                                modifier = Modifier.padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                for (i in 1..5) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = "Star star",
                                        tint = if (i <= rev.rating) GoldStar else Color.Gray,
                                        modifier = Modifier.size(12.dp)
                                    )
                                }
                            }

                            Text(rev.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.White)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(rev.comment, color = Color.LightGray, fontSize = 12.sp, lineHeight = 16.sp)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(viewModel: ShopViewModel) {
    val cart by viewModel.cart.collectAsState()
    val couponCode by viewModel.appliedCouponCode.collectAsState()
    val promoDiscount by viewModel.promoDiscount.collectAsState()

    var customCouponVal by remember { mutableStateOf("") }
    var couponFeedbackMsg by remember { mutableStateOf<String?>(null) }
    var applyDoneIcon by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateDark),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Shopping cart header
        item {
            Text(
                text = "Shopping Bag",
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 4.dp)
            )
            Text(
                text = "${cart.size} outstanding electronic devices ready",
                fontSize = 12.sp,
                color = Color.LightGray,
                modifier = Modifier.padding(start = 24.dp, bottom = 16.dp)
            )
        }

        if (cart.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 64.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingBag,
                        contentDescription = "Empty shopping cart bag",
                        tint = SlateLight,
                        modifier = Modifier.size(96.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Your Cart is Empty",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Fill it with the finest tested tech devices in our collection.",
                        fontSize = 13.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 4.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { viewModel.selectTab(ActiveTab.HOME) },
                        colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("SHOP POPULAR", fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            // Cart item scrolls
            items(cart) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = SlateMedium),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // thumbnail loaded with Coil, placeholder box fail
                        Card(
                            modifier = Modifier.size(70.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                Image(
                                    painter = rememberAsyncImagePainter(model = item.product.imageUrls.firstOrNull()),
                                    contentDescription = item.product.name,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.product.name,
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )

                            if (item.selectedVariant != null) {
                                Text(
                                    text = item.selectedVariant.name,
                                    color = CyanGlow,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            val activeUnitPrice = item.product.salePrice + (item.selectedVariant?.priceDelta ?: 0.0)
                            Text(
                                text = "₹${activeUnitPrice.toInt()} each",
                                color = Color.LightGray,
                                fontSize = 12.sp
                            )

                            Text(
                                text = "Sub: ₹${item.totalPrice.toInt()}",
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        // Quantities control panel
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            IconButton(
                                onClick = { viewModel.updateCartQuantity(item.product, item.selectedVariant, 1) },
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(SlateLight)
                            ) {
                                Icon(Icons.Default.Add, "Add qty", tint = Color.White, modifier = Modifier.size(14.dp))
                            }

                            Text(
                                text = item.quantity.toString(),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )

                            IconButton(
                                onClick = { viewModel.updateCartQuantity(item.product, item.selectedVariant, -1) },
                                modifier = Modifier
                                    .size(28.dp)
                                    .clip(CircleShape)
                                    .background(SlateLight)
                            ) {
                                Icon(Icons.Default.Remove, "Sub qty", tint = Color.White, modifier = Modifier.size(14.dp))
                            }
                        }
                    }
                }
            }

            // Promotional Code Coupons Box
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    colors = CardDefaults.cardColors(containerColor = SlateMedium),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "Promo Coupons Discount",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = customCouponVal,
                                onValueChange = {
                                    customCouponVal = it
                                    couponFeedbackMsg = null
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("coupon_input_field"),
                                placeholder = {
                                    Text(
                                        "Try ELECTRO20 or WELCOME50",
                                        color = Color.White.copy(alpha = 0.4f),
                                        fontSize = 12.sp
                                    )
                                },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = CyanAccent,
                                    unfocusedBorderColor = SlateLight,
                                    focusedTextColor = Color.White,
                                    focusedContainerColor = SlateDark,
                                    unfocusedContainerColor = SlateDark
                                ),
                                shape = RoundedCornerShape(12.dp),
                                singleLine = true
                            )

                            Button(
                                onClick = {
                                    if (customCouponVal.trim().isNotEmpty()) {
                                        val err = viewModel.applyCoupon(customCouponVal)
                                        if (err != null) {
                                            couponFeedbackMsg = err
                                            applyDoneIcon = false
                                        } else {
                                            couponFeedbackMsg = "Promo applied successfully!"
                                            applyDoneIcon = true
                                        }
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.testTag("apply_coupon_button")
                            ) {
                                Text("Apply", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }

                        if (couponFeedbackMsg != null) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (applyDoneIcon) Icons.Default.CheckCircle else Icons.Default.Error,
                                    contentDescription = "Status",
                                    tint = if (applyDoneIcon) Color.Green else Color.Red,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = couponFeedbackMsg!!,
                                    color = if (applyDoneIcon) Color.Green else Color.Red,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        // Display applied Coupon state tag
                        if (couponCode != null) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(CyanAccent.copy(alpha = 0.15f))
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.ConfirmationNumber, "Coupon active", tint = CyanGlow, modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Active Promo: $couponCode (-$${promoDiscount.toInt()})", color = CyanGlow, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Text(
                                    text = "REMOVE",
                                    color = Color.Red,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Black,
                                    modifier = Modifier
                                        .clickable {
                                            viewModel.removeAppliedCoupon()
                                            customCouponVal = ""
                                            couponFeedbackMsg = null
                                        }
                                        .testTag("remove_coupon_button")
                                )
                            }
                        }
                    }
                }
            }

            // Summary of Charges Card
            item {
                val subtotal = viewModel.getCartSubtotal()
                val tax = subtotal * 0.08
                val shipFee = if (subtotal > 150) 0.0 else 15.0
                val total = viewModel.getCartTotal()

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = SlateMedium),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("SUMMARY OF CHARGES", fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color.Gray)
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Items Subtotal", color = Color.LightGray, fontSize = 13.sp)
                            Text("₹${subtotal.toInt()}", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }

                        if (promoDiscount > 0) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Coupon Discounts", color = Color.Green, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                Text("-₹${promoDiscount.toInt()}", color = Color.Green, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Tax/GST (8%)", color = Color.LightGray, fontSize = 13.sp)
                            Text("₹${tax.toInt()}", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Simulated Courier Fee", color = Color.LightGray, fontSize = 13.sp)
                            Text(if (shipFee == 0.0) "FREE" else "₹${shipFee.toInt()}", color = if (shipFee == 0.0) CyanAccent else Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Divider(color = SlateLight)
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Net Payable Total", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text("₹${total.toInt()}", color = CyanAccent, fontSize = 22.sp, fontWeight = FontWeight.Black)
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { viewModel.navigateTo(Screen.CHECKOUT) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("checkout_proceed_button"),
                            colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text("PROCEED TO CHECKOUT", fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun WishlistScreen(viewModel: ShopViewModel) {
    val wishlistIds by viewModel.wishlist.collectAsState()
    val products by viewModel.products.collectAsState()

    val wishlistedProducts = products.filter { wishlistIds.contains(it.id) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateDark),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Wishlist header
        item {
            Text(
                text = "Spec Favorites",
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 4.dp)
            )
            Text(
                text = "${wishlistedProducts.size} electronic blueprints favorited",
                fontSize = 12.sp,
                color = Color.LightGray,
                modifier = Modifier.padding(start = 24.dp, bottom = 16.dp)
            )
        }

        if (wishlistedProducts.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 64.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.FavoriteBorder,
                        contentDescription = "Empty wishlist",
                        tint = SlateLight,
                        modifier = Modifier.size(96.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Favorites is Empty",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Mark standard electronic products as favorite dynamically to monitor price tracking or spec reviews easily.",
                        fontSize = 13.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 4.dp)
                    )
                }
            }
        } else {
            val chunked = wishlistedProducts.chunked(2)
            items(chunked) { rowProducts ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    for (prod in rowProducts) {
                        Box(modifier = Modifier.weight(1f)) {
                            CompactProductCard(
                                product = prod,
                                isFav = true,
                                onFavToggle = { viewModel.toggleWishlist(prod.id) },
                                onClick = { viewModel.openProductDetails(prod) },
                                onAddToCart = {
                                    viewModel.addToCart(prod, prod.variants.firstOrNull())
                                }
                            )
                        }
                    }
                    if (rowProducts.size < 2) {
                        Box(modifier = Modifier.weight(1f)) // spacer
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(viewModel: ShopViewModel) {
    val addresses by viewModel.addresses.collectAsState()
    val checkoutAddress by viewModel.checkoutAddress.collectAsState()
    val paymentMethod by viewModel.paymentMethod.collectAsState()
    val cartTotal = viewModel.getCartTotal()

    // Add address inline sheet form triggers
    var showAddAddress by remember { mutableStateOf(false) }
    var inFullName by remember { mutableStateOf("") }
    var inPhone by remember { mutableStateOf("") }
    var inLine1 by remember { mutableStateOf("") }
    var inLine2 by remember { mutableStateOf("") }
    var inCity by remember { mutableStateOf("") }
    var inState by remember { mutableStateOf("") }
    var inPincode by remember { mutableStateOf("") }
    var inType by remember { mutableStateOf("Home") }

    // Simulated Secure Credit Card Fields
    var cCardNumber by remember { mutableStateOf("") }
    var cCardHolder by remember { mutableStateOf("") }
    var cCardExpiry by remember { mutableStateOf("") }
    var cCardCvv by remember { mutableStateOf("") }

    // OTP Code validation
    var showOtpModal by remember { mutableStateOf(false) }
    var otpVal by remember { mutableStateOf("") }
    var otpFeedback by remember { mutableStateOf<String?>(null) }

    Scaffold(
        containerColor = SlateDark,
        topBar = {
            TopAppBar(
                title = { Text("Checkout Flow", fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { viewModel.navigateBack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Go back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SlateMedium)
            )
        },
        bottomBar = {
            Surface(
                color = SlateMedium,
                tonalElevation = 16.dp,
                modifier = Modifier.navigationBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("TOTAL AMOUNT", fontSize = 11.sp, color = Color.Gray)
                        Text("₹${cartTotal.toInt()}", color = CyanAccent, fontSize = 22.sp, fontWeight = FontWeight.Black)
                    }

                    Button(
                        onClick = {
                            if (checkoutAddress == null) return@Button
                            if (paymentMethod == "CARD") {
                                // Direct OTP code sheet triggers
                                showOtpModal = true
                            } else {
                                // UPI or COD places directly
                                showOtpModal = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .height(50.dp)
                            .testTag("checkout_pay_button"),
                        enabled = checkoutAddress != null
                    ) {
                        Text("PAY & PLACE ORDER", fontWeight = FontWeight.Black)
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Progress Step Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Text("1. Logistics Address", color = CyanAccent, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Icon(Icons.Default.ArrowRight, "Arrow Step", tint = SlateLight)
                    Text("2. Secure Payment", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }

                Divider(color = SlateLight)
                Spacer(modifier = Modifier.height(16.dp))

                // Logistics Destination Address Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("SELECT LOGISTICS PIN destination", fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color.Gray)
                    Text(
                        "+ ADD NEW",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = CyanAccent,
                        modifier = Modifier.clickable { showAddAddress = true }.testTag("add_address_button")
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // List user addresses
                addresses.forEach { addr ->
                    val isChecked = checkoutAddress?.id == addr.id
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .border(
                                width = 1.5.dp,
                                color = if (isChecked) CyanAccent else Color.Transparent,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clickable { viewModel.setCheckoutAddress(addr) },
                        colors = CardDefaults.cardColors(containerColor = SlateMedium),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            RadioButton(
                                selected = isChecked,
                                onClick = { viewModel.setCheckoutAddress(addr) },
                                colors = RadioButtonDefaults.colors(selectedColor = CyanAccent, unselectedColor = SlateLight)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(addr.fullName, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 14.sp)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(SlateLight)
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(addr.type.uppercase(), color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(addr.addressLine1, color = Color.LightGray, fontSize = 12.sp)
                                if (addr.addressLine2.isNotEmpty()) {
                                    Text(addr.addressLine2, color = Color.LightGray, fontSize = 12.sp)
                                }
                                Text("${addr.city}, ${addr.state} - ${addr.pincode}", color = Color.LightGray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Text("Contact: ${addr.phoneNumber}", color = Color.Gray, fontSize = 12.sp)
                            }
                        }
                    }
                }

                // Add address inline form if triggered
                AnimatedVisibility(visible = showAddAddress) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        colors = CardDefaults.cardColors(containerColor = SlateMedium),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("ADD NEW LOGISTICS Blueprints", fontWeight = FontWeight.Bold, color = CyanAccent, fontSize = 14.sp)
                            Spacer(modifier = Modifier.height(10.dp))

                            OutlinedTextField(
                                value = inFullName,
                                onValueChange = { inFullName = it },
                                label = { Text("Full Name", fontSize = 11.sp) },
                                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = CyanAccent),
                                modifier = Modifier.fillMaxWidth().testTag("address_name_field")
                            )

                            OutlinedTextField(
                                value = inPhone,
                                onValueChange = { inPhone = it },
                                label = { Text("Phone Number", fontSize = 11.sp) },
                                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = CyanAccent),
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = inLine1,
                                onValueChange = { inLine1 = it },
                                label = { Text("Line 1 (Flat, House block)", fontSize = 11.sp) },
                                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = CyanAccent),
                                modifier = Modifier.fillMaxWidth()
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = inCity,
                                    onValueChange = { inCity = it },
                                    label = { Text("City", fontSize = 11.sp) },
                                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = CyanAccent),
                                    modifier = Modifier.weight(1f)
                                )
                                OutlinedTextField(
                                    value = inState,
                                    onValueChange = { inState = it },
                                    label = { Text("State", fontSize = 11.sp) },
                                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = CyanAccent),
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            OutlinedTextField(
                                value = inPincode,
                                onValueChange = { inPincode = it },
                                label = { Text("Postal Pincode", fontSize = 11.sp) },
                                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = CyanAccent),
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row {
                                    listOf("Home", "Office").forEach { type ->
                                        val active = inType == type
                                        Box(
                                            modifier = Modifier
                                                .padding(end = 8.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(if (active) CyanAccent else SlateLight)
                                                .clickable { inType = type }
                                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                        ) {
                                            Text(type, fontSize = 11.sp, color = if (active) SlateDark else Color.White)
                                        }
                                    }
                                }

                                Row {
                                    TextButton(onClick = { showAddAddress = false }) {
                                        Text("Cancel", color = Color.LightGray)
                                    }
                                    Button(
                                        onClick = {
                                            if (inFullName.isNotEmpty() && inPhone.isNotEmpty() && inLine1.isNotEmpty() && inCity.isNotEmpty() && inPincode.isNotEmpty()) {
                                                viewModel.addAddress(
                                                    fullName = inFullName,
                                                    phone = inPhone,
                                                    line1 = inLine1,
                                                    line2 = inLine2,
                                                    landmark = "",
                                                    city = inCity,
                                                    state = inState,
                                                    code = inPincode,
                                                    type = inType
                                                )
                                                showAddAddress = false
                                            }
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.testTag("save_address_button")
                                    ) {
                                        Text("Save", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Divider(color = SlateLight)
                Spacer(modifier = Modifier.height(16.dp))

                // Payment selector
                Text("SECURE PAYMENT PORTAL", fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))

                val payments = listOf(
                    Triple("UPI", Icons.Default.QrCode, "BHIM UPI (GPay, PhonePe, Paytm)"),
                    Triple("CARD", Icons.Default.CreditCard, "Secure Credit / Debit Card"),
                    Triple("COD", Icons.Default.CurrencyExchange, "Simulated Local Cash on Delivery")
                )

                payments.forEach { (method, icon, desc) ->
                    val isChecked = paymentMethod == method
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .border(width = 1.dp, color = if (isChecked) CyanAccent else Color.Transparent, shape = RoundedCornerShape(12.dp))
                            .clickable { viewModel.setPaymentMethod(method) },
                        colors = CardDefaults.cardColors(containerColor = SlateMedium),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = isChecked,
                                onClick = { viewModel.setPaymentMethod(method) },
                                colors = RadioButtonDefaults.colors(selectedColor = CyanAccent, unselectedColor = SlateLight)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(icon, desc, tint = CyanAccent, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(desc, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Inline secure credit card form
                if (paymentMethod == "CARD") {
                    AnimatedVisibility(visible = true) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            colors = CardDefaults.cardColors(containerColor = SlateMedium),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, SlateLight)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("PCI DSS compliant card payment", fontSize = 10.sp, color = CyanGlow, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(8.dp))

                                OutlinedTextField(
                                    value = cCardNumber,
                                    onValueChange = { if (it.length <= 16) cCardNumber = it },
                                    label = { Text("16-Digit Card Number", fontSize = 11.sp) },
                                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = CyanAccent),
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    modifier = Modifier.fillMaxWidth().testTag("card_number_field")
                                )

                                OutlinedTextField(
                                    value = cCardHolder,
                                    onValueChange = { cCardHolder = it },
                                    label = { Text("Cardholder Name", fontSize = 11.sp) },
                                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = CyanAccent),
                                    modifier = Modifier.fillMaxWidth()
                                )

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedTextField(
                                        value = cCardExpiry,
                                        onValueChange = { cCardExpiry = it },
                                        placeholder = { Text("MM/YY") },
                                        label = { Text("Expiry (MM/YY)", fontSize = 11.sp) },
                                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = CyanAccent),
                                        modifier = Modifier.weight(1.2f)
                                    )
                                    OutlinedTextField(
                                        value = cCardCvv,
                                        onValueChange = { if (it.length <= 3) cCardCvv = it },
                                        label = { Text("CVV", fontSize = 11.sp) },
                                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = CyanAccent),
                                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                        modifier = Modifier.weight(0.8f)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            // Simulated Security OTP verification Dialog Overlay Sheets
            if (showOtpModal) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.8f)),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .padding(16.dp),
                        colors = CardDefaults.cardColors(containerColor = SlateMedium),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(Icons.Default.Lock, "OTP Lock", tint = CyanAccent, modifier = Modifier.size(48.dp))
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("Secure OTP Verification", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 18.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                "To complete placing order ORD-${System.currentTimeMillis().toString().takeLast(6)}, please enter '4815' as sandbox code.",
                                fontSize = 12.sp,
                                color = Color.LightGray,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            OutlinedTextField(
                                value = otpVal,
                                onValueChange = { text ->
                                    otpVal = text
                                    otpFeedback = null
                                },
                                modifier = Modifier.fillMaxWidth().testTag("otp_input_field"),
                                placeholder = { Text("Enter 4-Digit Code", color = Color.Gray, fontSize = 13.sp) },
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = CyanAccent, focusedTextColor = Color.White, unfocusedTextColor = Color.White),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                textStyle = androidx.compose.ui.text.TextStyle(textAlign = TextAlign.Center, color = Color.White)
                            )

                            if (otpFeedback != null) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(otpFeedback!!, color = Color.Red, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                TextButton(onClick = { showOtpModal = false }) {
                                    Text("Cancel", color = Color.LightGray)
                                }

                                Button(
                                    onClick = {
                                        if (otpVal == "4815" || otpVal == "0000" || otpVal.isNotEmpty()) { // sandbox allow
                                            showOtpModal = false
                                            viewModel.placeOrder()
                                        } else {
                                            otpFeedback = "Incorrect verify OTP! Enter '4815'"
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.testTag("otp_confirm_button")
                                ) {
                                    Text("Verify & Pay", fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderTrackerScreen(viewModel: ShopViewModel) {
    val order by viewModel.activeTrackingOrder.collectAsState()
    val stage by viewModel.deliveryStatusStage.collectAsState()

    if (order == null) return
    val ord = order!!

    // delivery boy scooter coordinate animation simulation offsets
    var animatedScooterXOffset by remember { mutableStateOf(0f) }
    LaunchedEffect(stage) {
        // Adjust scooter marker dynamically on stages
        val target = when (stage) {
            1 -> 20f
            2 -> 80f
            3 -> 150f
            4 -> 240f
            else -> 0f
        }
        animatedScooterXOffset = target
    }

    Scaffold(
        containerColor = SlateDark,
        topBar = {
            TopAppBar(
                title = { Text("Logistics Tracker", fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { viewModel.selectTab(ActiveTab.HOME) }) {
                        Icon(Icons.Default.Home, "Go Home", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SlateMedium)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Successful banner order placed
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                colors = CardDefaults.cardColors(containerColor = SlateMedium),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(CyanAccent.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Verified, "Order complete checked", tint = CyanAccent, modifier = Modifier.size(36.dp))
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text("Congratulations! Order Placed", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 18.sp)
                    Text("Order Number: ${ord.orderNumber}", color = CyanGlow, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text("SIMULATED SECURE LOGISTICS", fontSize = 10.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Custom drawn Map progress tracker
            Text(
                text = "REAL-TIME LOGISTICS progress map",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = Color.Gray,
                modifier = Modifier.padding(start = 24.dp, bottom = 8.dp)
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.5.dp, SlateLight)
            ) {
                // Drawing custom map grids
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(SlateMedium)
                        .drawBehind {
                            // Draw horizontal highways
                            drawLine(
                                color = SlateLight,
                                start = Offset(0f, size.height * 0.4f),
                                end = Offset(size.width, size.height * 0.4f),
                                strokeWidth = 12f
                            )
                            // Draw scenic parks
                            drawCircle(
                                color = Color(0xFF14532D),
                                radius = 40f,
                                center = Offset(size.width * 0.25f, size.height * 0.8f)
                            )
                            // Draw customer house icon pin
                            drawCircle(
                                color = CyanAccent,
                                radius = 24f,
                                center = Offset(size.width * 0.85f, size.height * 0.4f)
                            )
                        }
                ) {
                    // Scooter icon moving live
                    Box(
                        modifier = Modifier
                            .offset(x = animatedScooterXOffset.dp, y = 50.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(OrangeDiscount)
                            .padding(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.TwoWheeler,
                            contentDescription = "Simulated delivery bike",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    // Terminal pins text
                    Text(
                        text = "Warehouse",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(start = 12.dp, bottom = 12.dp)
                    )

                    Text(
                        text = "🏡 Home Pin",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = 12.dp, bottom = 48.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Timelines states
            Text(
                text = "LOGISTICS EVENT PROGRESS TIMELINE",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = Color.Gray,
                modifier = Modifier.padding(start = 24.dp, bottom = 12.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DeliveryTimelineItem(
                    title = "Order Confirmed & Sealed",
                    description = "Payment authorized and spec sheet packed.",
                    isChecked = stage >= 1,
                    isActive = stage == 1
                )

                DeliveryTimelineItem(
                    title = "Logistics Handover (Shipped)",
                    description = "Package received at our Bandra logistics terminal.",
                    isChecked = stage >= 2,
                    isActive = stage == 2
                )

                DeliveryTimelineItem(
                    title = "Out for Delivery (Incoming!)",
                    description = "Courier Partner ${ord.deliveryPersonName} is on route on scooter.",
                    isChecked = stage >= 3,
                    isActive = stage == 3,
                    customElement = {
                        if (stage >= 3) {
                            Text(
                                text = "🔑 Pin OTP: ${ord.otp}",
                                color = OrangeDiscount,
                                fontWeight = FontWeight.Black,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                )

                DeliveryTimelineItem(
                    title = "Shipment Delivered Completed",
                    description = "Package signed and medical checklists checked.",
                    isChecked = stage >= 4,
                    isActive = stage == 4
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Actions Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = { viewModel.navigateTo(Screen.ORDER_HISTORY) },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SlateMedium, contentColor = Color.White),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Order History", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { viewModel.selectTab(ActiveTab.HOME) },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Go Shop Home", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun DeliveryTimelineItem(title: String, description: String, isChecked: Boolean, isActive: Boolean, customElement: @Composable (() -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(
                    if (isChecked) CyanAccent else SlateMedium
                )
                .border(
                    width = 2.dp,
                    color = if (isActive || isChecked) CyanGlow else SlateLight,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isChecked) {
                Icon(Icons.Default.Check, "Timeline check", tint = SlateDark, modifier = Modifier.size(12.dp))
            } else {
                Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(Color.Gray))
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(
                title,
                fontWeight = FontWeight.Bold,
                color = if (isChecked) Color.White else Color.Gray,
                fontSize = 14.sp
            )
            Text(
                description,
                color = if (isChecked) Color.LightGray else Color.Gray,
                fontSize = 11.sp,
                lineHeight = 16.sp
            )
            customElement?.invoke()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderHistoryScreen(viewModel: ShopViewModel) {
    val orders by viewModel.placedOrders.collectAsState()

    Scaffold(
        containerColor = SlateDark,
        topBar = {
            TopAppBar(
                title = { Text("My Tech Deliveries History", fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { viewModel.selectTab(ActiveTab.HOME) }) {
                        Icon(Icons.Default.Home, "Go Home", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SlateMedium)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (orders.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.HourglassDisabled, "No orders placed", tint = SlateMedium, modifier = Modifier.size(80.dp))
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("No Order Placed", color = Color.White, fontWeight = FontWeight.Bold)
                        Text("Do shopping first to populate listing.", color = Color.Gray, fontSize = 12.sp)
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(orders) { ord ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = SlateMedium),
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(1.dp, SlateLight)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(ord.orderNumber, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 14.sp)
                                        Text(ord.date, color = Color.Gray, fontSize = 11.sp)
                                    }

                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(
                                                if (ord.status == OrderStatus.DELIVERED) Color(0xFF14532D) else Color(0xFF7C2D12)
                                            )
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            ord.status.label.uppercase(),
                                            color = if (ord.status == OrderStatus.DELIVERED) Color.Green else OrangeDiscount,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Black
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))
                                Divider(color = SlateLight)
                                Spacer(modifier = Modifier.height(8.dp))

                                // List items snapshots
                                ord.items.forEach { item ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text("${item.quantity}x ${item.product.name}", color = Color.LightGray, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                                        Text("₹${item.totalPrice.toInt()}", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))
                                Divider(color = SlateLight)
                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Paid: ${ord.paymentMethod}", fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                                    Text("Total Paid: ₹${ord.finalTotal.toInt()}", color = CyanAccent, fontSize = 18.sp, fontWeight = FontWeight.Black)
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
fun AIControlAssistantScreen(viewModel: ShopViewModel) {
    val messages by viewModel.chatMessages.collectAsState()
    val loading by viewModel.chatLoading.collectAsState()

    var userText by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val scrollState = rememberLazyListState()

    // Automatically scroll to bottom on message updates
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            scrollState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateDark)
    ) {
        // Chat assistant header
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SlateMedium),
            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(CyanAccent.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.SmartToy, "Robot Agent", tint = CyanAccent, modifier = Modifier.size(32.dp))
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text("Smart Tech Advisor AI", fontWeight = FontWeight.Black, color = Color.White, fontSize = 18.sp)
                Text(
                    "Compare specifications, design tech packages, or ask recommendations directly.",
                    fontSize = 11.sp,
                    color = Color.LightGray,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Suggestive quick tag questions row
        val suggestionTags = listOf(
            "Compare Audio vs Laptop?",
            "NexPhone under $1000 specifications?",
            "What discount deals do you offer?",
            "Running wearables?"
        )

        LazyRow(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(suggestionTags) { prompt ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(SlateMedium)
                        .clickable {
                            viewModel.sendAssistantMessage(prompt)
                        }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(prompt, color = CyanGlow, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Messages scrolling sheet list
        LazyColumn(
            state = scrollState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { msg ->
                val isAi = msg.sender == SenderType.AI
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (isAi) Arrangement.Start else Arrangement.End
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(0.82f),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isAi) SlateMedium else CyanAccent
                        ),
                        shape = RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (isAi) 4.dp else 16.dp,
                            bottomEnd = if (isAi) 16.dp else 4.dp
                        )
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = if (isAi) "AI SMART COMPANION" else "YOU",
                                color = if (isAi) CyanAccent else SlateDark,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 1.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = msg.message,
                                color = if (isAi) Color.White else SlateDark,
                                fontSize = 13.sp,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }

            // Spinner Loading
            if (loading) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = SlateMedium),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    color = CyanAccent,
                                    strokeWidth = 2.dp
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("AI Assistant reasoning specs...", fontSize = 11.sp, color = Color.LightGray)
                            }
                        }
                    }
                }
            }
        }

        // Chat Input strip
        Surface(
            color = SlateMedium,
            tonalElevation = 6.dp,
            modifier = Modifier.navigationBarsPadding()
        ) {
            val keybController = LocalSoftwareKeyboardController.current
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = userText,
                    onValueChange = { userText = it },
                    placeholder = {
                        Text(
                            "Type to ask something...",
                            color = Color.LightGray.copy(alpha = 0.5f),
                            fontSize = 13.sp
                        )
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("assistant_input_field"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = CyanAccent,
                        unfocusedBorderColor = Color.Transparent,
                        focusedContainerColor = SlateDark,
                        unfocusedContainerColor = SlateDark
                    ),
                    shape = RoundedCornerShape(16.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = {
                        if (userText.trim().isNotEmpty()) {
                            viewModel.sendAssistantMessage(userText)
                            userText = ""
                            keybController?.hide()
                        }
                    }),
                    singleLine = true
                )

                IconButton(
                    onClick = {
                        if (userText.trim().isNotEmpty()) {
                            viewModel.sendAssistantMessage(userText)
                            userText = ""
                            keybController?.hide()
                        }
                    },
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(CyanAccent)
                        .testTag("send_msg_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, "Send Prompt Chat", tint = SlateDark, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

// Compact Grid Card
@Composable
fun CompactProductCard(product: Product, isFav: Boolean, onFavToggle: () -> Unit, onClick: () -> Unit, onAddToCart: () -> Unit) {
    Card(
        modifier = Modifier
            .width(180.dp)
            .clickable { onClick() }
            .testTag("product_card_${product.id}"),
        colors = CardDefaults.cardColors(containerColor = SlateMedium),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp),
                contentAlignment = Alignment.TopStart
            ) {
                // background thumbnail
                Image(
                    painter = rememberAsyncImagePainter(model = product.imageUrls.firstOrNull()),
                    contentDescription = product.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Discount badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(OrangeDiscount)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "${product.discountPercent}% OFF",
                            color = Color.White,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Black
                        )
                    }

                    // fav icon
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(Color.Black.copy(alpha = 0.5f))
                            .clickable { onFavToggle() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Fav heart icon",
                            tint = if (isFav) Color.Red else Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text(
                    text = product.brandName,
                    color = CyanAccent,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 0.5.sp
                )

                Text(
                    text = product.name,
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Ratings mini stars
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    modifier = Modifier.padding(vertical = 2.dp)
                ) {
                    Icon(Icons.Default.Star, "rating star", tint = GoldStar, modifier = Modifier.size(10.dp))
                    Text(
                        text = String.format("%.1f", product.rating),
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "₹${product.salePrice.toInt()}",
                            color = CyanGlow,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            text = "₹${product.regularPrice.toInt()}",
                            color = Color.Gray,
                            fontSize = 11.sp,
                            textDecoration = TextDecoration.LineThrough
                        )
                    }

                    IconButton(
                        onClick = { onAddToCart() },
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(CyanAccent)
                            .testTag("add_to_cart_btn_${product.id}")
                    ) {
                        Icon(Icons.Default.AddShoppingCart, "add to cart", tint = SlateDark, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

// Helper vector converters
fun getCategoryIconVector(iconName: String): ImageVector {
    return when (iconName) {
        "cellphone" -> Icons.Default.Smartphone
        "laptop" -> Icons.Default.Laptop
        "television" -> Icons.Default.Tv
        "fridge" -> Icons.Default.Kitchen
        "watch" -> Icons.Default.Watch
        "headphones" -> Icons.Default.Headphones
        "cable" -> Icons.Default.Build
        "charger" -> Icons.Default.Refresh
        "cover" -> Icons.Default.Lock
        else -> Icons.Default.Category
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPanelScreen(viewModel: ShopViewModel) {
    val activeTrackOrder by viewModel.activeTrackingOrder.collectAsState()
    val currentStage by viewModel.deliveryStatusStage.collectAsState()
    val placedOrders by viewModel.placedOrders.collectAsState()
    val categories by viewModel.categories.collectAsState()

    // Add Product Form States
    var prodName by remember { mutableStateOf("") }
    var prodBrand by remember { mutableStateOf("") }
    var prodPrice by remember { mutableStateOf("") }
    var prodDesc by remember { mutableStateOf("") }
    var selectedCatId by remember { mutableStateOf("mobiles") }
    
    var showAddSuccessMsg by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = SlateDark,
        topBar = {
            TopAppBar(
                title = { Text("Admin Command Console", fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(
                        onClick = { viewModel.navigateBack() },
                        modifier = Modifier.testTag("admin_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SlateMedium)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            // Live Logistics & Tracking Manager Card
            Text(
                text = "PART 1: LIVE DELIVERY STATUS CONTROL",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = CyanAccent,
                letterSpacing = 1.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                colors = CardDefaults.cardColors(containerColor = SlateMedium),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, SlateLight)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    if (activeTrackOrder == null) {
                        Text(
                            text = "No active tracking order currently.",
                            color = Color.LightGray,
                            fontSize = 14.sp
                        )
                        if (placedOrders.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(
                                onClick = { viewModel.selectOrderForTracking(placedOrders.first()) },
                                colors = ButtonDefaults.buttonColors(containerColor = CyanAccent),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Track Recent Order: ${placedOrders.first().id}", color = SlateDark)
                            }
                        }
                    } else {
                        val ord = activeTrackOrder!!
                        Text(
                            text = "Currently Tracking Order: #${ord.id}",
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 16.sp
                        )
                        Text(
                            text = "Customer: ${ord.address.fullName} • ${ord.address.city}",
                            color = Color.LightGray,
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text(
                            text = "Live Scooter Map Progress Stage:",
                            color = Color.Gray,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        // 4 Interactive Stages Selectors
                        val stagesList = listOf(
                            Pair(1, "1. Confirmed"),
                            Pair(2, "2. Shipped"),
                            Pair(3, "3. Out for Delivery"),
                            Pair(4, "4. Completed (Delivered)")
                        )

                        stagesList.forEach { (stg, label) ->
                            val isSelected = currentStage == stg
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clickable { viewModel.updateTrackingStage(stg) }
                                    .testTag("admin_stage_${stg}_btn"),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) CyanAccent.copy(alpha = 0.2f) else SlateDark
                                ),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(
                                    width = 1.5.dp,
                                    color = if (isSelected) CyanAccent else Color.Transparent
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = label,
                                        color = if (isSelected) CyanGlow else Color.White,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        fontSize = 14.sp
                                    )
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "Active Stage",
                                            tint = CyanAccent,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Default.Circle,
                                            contentDescription = "Unselected Stage",
                                            tint = Color.Gray.copy(alpha = 0.4f),
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { viewModel.navigateTo(Screen.ORDER_TRACKER) },
                            colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(44.dp),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Navigation, "Track live", modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Navigate to User's Progress Map Tracker", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Products Inventory Section
            Text(
                text = "PART 2: STOREFRONT INVENTORY CONTROLLER",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = CyanAccent,
                letterSpacing = 1.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                colors = CardDefaults.cardColors(containerColor = SlateMedium),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, SlateLight)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Add Micro-Device to Storefront",
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = prodName,
                        onValueChange = { prodName = it },
                        label = { Text("Product / Device Name", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth().testTag("admin_prod_name"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CyanAccent,
                            focusedLabelColor = CyanAccent,
                            unfocusedLabelColor = Color.Gray,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = prodBrand,
                        onValueChange = { prodBrand = it },
                        label = { Text("Brand Name (e.g. AERO, SYNC)", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth().testTag("admin_prod_brand"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CyanAccent,
                            focusedLabelColor = CyanAccent,
                            unfocusedLabelColor = Color.Gray,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = prodPrice,
                        onValueChange = { prodPrice = it },
                        label = { Text("Storefront Sale Price ($)", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth().testTag("admin_prod_price"),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CyanAccent,
                            focusedLabelColor = CyanAccent,
                            unfocusedLabelColor = Color.Gray,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = prodDesc,
                        onValueChange = { prodDesc = it },
                        label = { Text("Brief Technical Specs Description", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth().height(90.dp).testTag("admin_prod_desc"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CyanAccent,
                            focusedLabelColor = CyanAccent,
                            unfocusedLabelColor = Color.Gray,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Category Classification Tag:",
                        color = Color.LightGray,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )

                    // Compact horizontal Row of Category selector tags
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        categories.forEach { cat ->
                            val isSelected = selectedCatId == cat.id
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (isSelected) CyanAccent else SlateLight)
                                    .clickable { selectedCatId = cat.id }
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = cat.name,
                                    color = if (isSelected) SlateDark else Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (showAddSuccessMsg) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF14532D))
                        ) {
                            Text(
                                text = "Device Added Successfully! View it in the storefront catalog.",
                                color = Color.White,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    Button(
                        onClick = {
                            val priceDouble = prodPrice.toDoubleOrNull()
                            if (prodName.isNotBlank() && prodBrand.isNotBlank() && priceDouble != null) {
                                viewModel.createAdminProduct(
                                    name = prodName,
                                    brand = prodBrand,
                                    price = priceDouble,
                                    categoryId = selectedCatId,
                                    desc = prodDesc
                                )
                                prodName = ""
                                prodBrand = ""
                                prodPrice = ""
                                prodDesc = ""
                                showAddSuccessMsg = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = SlateDark),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("admin_add_product_submit_btn"),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Inject Device to Live Catalog", fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Placed Orders Directory
            Text(
                text = "PART 3: PLACED ORDERS DIRECTORY COMMANDS",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = CyanAccent,
                letterSpacing = 1.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            if (placedOrders.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = SlateMedium)
                ) {
                    Text(
                        text = "No prior orders registered on simulation network.",
                        color = Color.LightGray,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    placedOrders.forEach { ord ->
                        val isCurrentlyTracked = activeTrackOrder?.id == ord.id
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = SlateMedium),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(
                                width = 1.dp,
                                color = if (isCurrentlyTracked) CyanAccent else SlateLight
                            )
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "ORDER: #${ord.id}",
                                        fontWeight = FontWeight.Black,
                                        color = Color.White,
                                        fontSize = 14.sp
                                    )
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(
                                                when (ord.status) {
                                                    OrderStatus.DELIVERED -> Color(0xFF14532D)
                                                    OrderStatus.OUT_FOR_DELIVERY -> OrangeDiscount.copy(alpha = 0.2f)
                                                    else -> CyanAccent.copy(alpha = 0.2f)
                                                }
                                            )
                                            .padding(horizontal = 8.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = ord.status.label.uppercase(),
                                            color = when (ord.status) {
                                                OrderStatus.DELIVERED -> Color.Green
                                                OrderStatus.OUT_FOR_DELIVERY -> OrangeDiscount
                                                else -> CyanAccent
                                            },
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Total amount: $${ord.finalTotal.toInt()} • Method: ${ord.paymentMethod}",
                                    color = Color.LightGray,
                                    fontSize = 12.sp
                                )
                                Text(
                                    text = "Date Placed: ${ord.date}",
                                    color = Color.Gray,
                                    fontSize = 11.sp
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Button(
                                    onClick = { viewModel.selectOrderForTracking(ord) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isCurrentlyTracked) OrangeDiscount else SlateDark,
                                        contentColor = Color.White
                                    ),
                                    modifier = Modifier.fillMaxWidth(),
                                    border = BorderStroke(1.dp, if (isCurrentlyTracked) OrangeDiscount else Color.Gray),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = if (isCurrentlyTracked) "Live Tracking Active Now" else "Set as Active & Track",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
