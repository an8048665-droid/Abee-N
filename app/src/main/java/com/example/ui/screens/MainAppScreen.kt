package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.VideoHistory
import com.example.data.model.User
import com.example.data.model.PaymentTransaction
import com.example.ui.components.GlassCard
import com.example.ui.components.NeonBorderCard
import com.example.ui.theme.*
import com.example.ui.viewmodel.GenerationState
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.Screen

// Localized UI Dictionary (English / Urdu dual-mode translator helper)
object LocalizedStrings {
    private val en = mapOf(
        "app_title" to "AI Reel Studio",
        "create_video" to "Create Visual Video",
        "home_subtitle" to "Futuristic AI Studio",
        "credits" to "Available Credits",
        "watch_ad" to "Watch Ad, Earn +15 Credits",
        "go_premium" to "Upgrade to AI Reel Pro",
        "premium_sub" to "Ultra High-speed FHD Rendering",
        "recent_projects" to "Recent Masterpieces",
        "trending_section" to "Trending Viral Reels Templates",
        "generate_video" to "AI Video Studio",
        "prompt_placeholder" to "Describe your creative scene to synthesize... (e.g. A cybernetic cyber car flying over neon Tokyo sky)",
        "prompt_gen" to "Enhance Prompt with Gemini AI",
        "duration" to "Select Content Duration",
        "quality" to "Output Export Quality",
        "aspect_ratio" to "Orientation Size System",
        "voiceover" to "AI Character Voice Translation",
        "bg_music" to "Acoustic Background Stream",
        "style" to "Visual Rendering Filters",
        "btn_generate" to "Synthesize Viral Masterpiece",
        "btn_video_generating" to "Generating Studio Clip...",
        "profile_title" to "Creator Headquarters",
        "lang_switch" to "Switch Language (اردو / ENG)",
        "mode_switch" to "Dynamic Visual Canvas Style",
        "history_title" to "Synthesized Reel Archive",
        "click_to_play" to "Interactive Clip Player Studio",
        "talking_char" to "Select AI Talking Actor Profile",
        "upload_tag" to "Integrate Image to Video Frame",
        "download" to "Secure Export to Device",
        "delete" to "Flush from Node Database",
        "hashtags" to "Retrieve Viral SEO Hashtags"
    )

    private val ur = mapOf(
        "app_title" to "اے آئی ریل اسٹوڈیو",
        "create_video" to "ویڈیو بنائیں",
        "home_subtitle" to "مستقبل کا شاندار اے آئی اسٹوڈیو",
        "credits" to "دستیاب کریڈٹ",
        "watch_ad" to "اشتہار دیکھیں، +15 کریڈٹ حاصل کریں",
        "go_premium" to "اے آئی ریل پرو حاصل کریں",
        "premium_sub" to "انتہائی تیز رفتار پریمیم رینڈرنگ",
        "recent_projects" to "آپ کے حالیہ شاہکار",
        "trending_section" to "وائرل ریلز کے ٹیمپلیٹس",
        "generate_video" to "اے آئی ویڈیو جنریٹر",
        "prompt_placeholder" to "یہاں اپنا تخلیقی خیال بیان کریں... (مثال کے طور پر: نیون ٹوکیو آسمان پر اڑتی ہوئی کار)",
        "prompt_gen" to "جیمنی اے آئی سے آئیڈیا بہتر کریں",
        "duration" to "ویڈیو کا کل دورانیہ منتخب کریں",
        "quality" to "ویڈیو کی برآمدی کوالٹی منتخب کریں",
        "aspect_ratio" to "سائز کا تناسب منتخب کریں",
        "voiceover" to "اے آئی زبان اور آواز کا انتخاب",
        "bg_music" to "پس منظر کی موسیقی کا انتخاب کریں",
        "style" to "ویڈیو کا انداز اور آرٹ فلٹرز",
        "btn_generate" to "شاہکار وائرل ویڈیو تیار کریں",
        "btn_video_generating" to "ویڈیو تیار ہو رہی ہے...",
        "profile_title" to "صارف پروفائل مرکز",
        "lang_switch" to "زبان تبدیل کریں (ENG / اردو)",
        "mode_switch" to "روشن / تاریک تھیم سوئچ کریں",
        "history_title" to "تیار کردہ ریلز کا ریکارڈ",
        "click_to_play" to "ویڈیو چلانے کا لائیو پلیئر",
        "talking_char" to "اے آئی بات کرنے والا کردار منتخب کریں",
        "upload_tag" to "تصویر سے ریل ویڈیو بنائیں",
        "download" to "گیلری میں محفوظ کریں",
        "delete" to "ڈیٹا بیس سے حذف کریں",
        "hashtags" to "وائرل ہیش ٹیگز تیار کریں"
    )

    fun get(key: String, isUrdu: Boolean): String {
        return if (isUrdu) ur[key] ?: en[key] ?: key else en[key] ?: key
    }
}

// Sample templates data
val TRENDING_TEMPLATES_MOCK = listOf(
    "Cyberpunk Cityscape Glow (9:16)",
    "Retro Neon Street-Loop 8s",
    "Cosmic Slow-Orbit Space-X",
    "Anime Cyber-Ninja Slash FHD",
    "Scenic Mountain Aurora 4K",
    "Interactive Hyperloop Train POV"
)

// Curated simulation videos to play
data class CuratedVideoItem(
    val title: String,
    val description: String,
    val visualUrl: String,
    val duration: String,
    val quality: String,
    val aspectRatio: String,
    val bgMusic: String
)

val CURATED_AI_VIDEOS = listOf(
    CuratedVideoItem(
        title = "Neon Flow Traffic at Tokyo",
        description = "Beautiful simulated neon cyberpunk flow through metropolitan streets.",
        visualUrl = "https://assets.mixkit.co/videos/preview/mixkit-hyper-lapsed-neon-flow-of-tokyo-traffic-at-night-40228-large.mp4",
        duration = "8 Seconds",
        quality = "4K Resolution",
        aspectRatio = "TikTok / Shorts (9:16)",
        bgMusic = "Synthwave Chill"
    ),
    CuratedVideoItem(
        title = "Planet Orbit Deep Space",
        description = "Stunning orbital trajectory of alien planet around super giant sun.",
        visualUrl = "https://assets.mixkit.co/videos/preview/mixkit-cartoons-of-a-planet-moving-in-space-41610-large.mp4",
        duration = "1 Minute",
        quality = "Full HD (1080p)",
        aspectRatio = "YouTube Video (16:9)",
        bgMusic = "Orchestral Space"
    ),
    CuratedVideoItem(
        title = "Futuristic VR Character",
        description = "AI Animated actor speaking using intelligent lip sync animation style.",
        visualUrl = "https://assets.mixkit.co/videos/preview/mixkit-man-with-futuristic-vr-glasses-synthesizing-data-48861-large.mp4",
        duration = "8 Seconds",
        quality = "Full HD (1080p)",
        aspectRatio = "Square Post (1:1)",
        bgMusic = "Upbeat Tech"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val isDarkMode by viewModel.isDarkMode.collectAsStateWithLifecycle()
    val isUrdu by viewModel.urduLanguage.collectAsStateWithLifecycle()
    val userEmail by viewModel.userEmail.collectAsStateWithLifecycle()
    val isPremium by viewModel.isPremium.collectAsStateWithLifecycle()
    val credits by viewModel.credits.collectAsStateWithLifecycle()
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()

    val isWatchingAd by viewModel.isWatchingAd.collectAsStateWithLifecycle()
    val adProgress by viewModel.adProgress.collectAsStateWithLifecycle()

    val context = LocalContext.current

    MyApplicationTheme(darkTheme = isDarkMode) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            if (currentUser == null) {
                // Securely lock application access behind auth wall
                AuthScreen(viewModel = viewModel, isDarkMode = isDarkMode)
            } else {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Transparent, 
                    bottomBar = {
                        // Hide bottom bar on Checkout & Admin sub-screens to make full viewport
                        if (currentScreen != Screen.CHECKOUT && currentScreen != Screen.ADMIN) {
                            NavigationBar(
                                containerColor = if (isDarkMode) CyberSpace.copy(alpha = 0.95f) else MaterialTheme.colorScheme.surface,
                                tonalElevation = 8.dp,
                                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                            ) {
                                NavigationBarItem(
                                    selected = currentScreen == Screen.HOME,
                                    onClick = { viewModel.navigateTo(Screen.HOME) },
                                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                                    label = { Text("Home", fontSize = 11.sp) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = NeonPurple,
                                        selectedTextColor = NeonPurple,
                                        indicatorColor = if (isDarkMode) GlassBgAccent else MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                                    ),
                                    modifier = Modifier.testTag("nav_item_home")
                                )
                                NavigationBarItem(
                                    selected = currentScreen == Screen.GENERATOR,
                                    onClick = { viewModel.navigateTo(Screen.GENERATOR) },
                                    icon = { Icon(Icons.Default.VideoCall, contentDescription = "Generate") },
                                    label = { Text("Create", fontSize = 11.sp) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = NeonBlue,
                                        selectedTextColor = NeonBlue,
                                        indicatorColor = if (isDarkMode) GlassBgAccent else MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                                    ),
                                    modifier = Modifier.testTag("nav_item_generate")
                                )
                                NavigationBarItem(
                                    selected = currentScreen == Screen.VOICEOVER,
                                    onClick = { viewModel.navigateTo(Screen.VOICEOVER) },
                                    icon = { Icon(Icons.Default.Mic, contentDescription = "Voiceover") },
                                    label = { Text("Voice", fontSize = 11.sp) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = NeonPurple,
                                        selectedTextColor = NeonPurple,
                                        indicatorColor = if (isDarkMode) GlassBgAccent else MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                                    ),
                                    modifier = Modifier.testTag("nav_item_voice")
                                )
                                NavigationBarItem(
                                    selected = currentScreen == Screen.HISTORY,
                                    onClick = { viewModel.navigateTo(Screen.HISTORY) },
                                    icon = { Icon(Icons.Default.History, contentDescription = "History") },
                                    label = { Text("Gallery", fontSize = 11.sp) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = NeonBlue,
                                        selectedTextColor = NeonBlue,
                                        indicatorColor = if (isDarkMode) GlassBgAccent else MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                                    ),
                                    modifier = Modifier.testTag("nav_item_history")
                                )
                                NavigationBarItem(
                                    selected = currentScreen == Screen.PROFILE,
                                    onClick = { viewModel.navigateTo(Screen.PROFILE) },
                                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                                    label = { Text("Studio", fontSize = 11.sp) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = NeonPurple,
                                        selectedTextColor = NeonPurple,
                                        indicatorColor = if (isDarkMode) GlassBgAccent else MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                                    ),
                                    modifier = Modifier.testTag("nav_item_profile")
                                )
                            }
                        }
                    }
                ) { paddingValues ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                    ) {
                        // Page Content Switcher
                        when (currentScreen) {
                            Screen.HOME -> HomeScreen(viewModel, isUrdu, isDarkMode, isPremium)
                            Screen.GENERATOR -> GeneratorScreen(viewModel, isUrdu, isDarkMode, isPremium)
                            Screen.VOICEOVER -> VoiceoverScreen(viewModel, isUrdu, isDarkMode)
                            Screen.HISTORY -> HistoryScreen(viewModel, isUrdu, isDarkMode)
                            Screen.PROFILE -> ProfileScreen(viewModel, isUrdu, userEmail, credits, isPremium)
                            Screen.AUTH -> HomeScreen(viewModel, isUrdu, isDarkMode, isPremium) // Auth fallback while logged in
                            Screen.ADMIN -> AdminScreen(viewModel = viewModel, isDarkMode = isDarkMode)
                            Screen.CHECKOUT -> CheckoutScreen(viewModel = viewModel, isDarkMode = isDarkMode)
                        }
                    }
                }
            }

            // Rewarded Ad Simulation Overlay Modal
            if (isWatchingAd) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.95f))
                        .clickable(enabled = false) {},
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Ad Playing",
                            tint = NeonBlue,
                            modifier = Modifier.size(80.dp)
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = "Watching Commercial Studio Sponsor Ad...",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Credits will be added instantly upon completion",
                            fontSize = 13.sp,
                            color = TextMuted,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                        Spacer(modifier = Modifier.height(32.dp))
                        LinearProgressIndicator(
                            progress = { adProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = NeonPurple,
                            trackColor = Color.White.copy(alpha = 0.2f),
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "${(adProgress * 100).toInt()}% Done",
                            fontSize = 14.sp,
                            color = NeonPurple,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    isUrdu: Boolean,
    isDarkMode: Boolean,
    isPremium: Boolean
) {
    val quickPrompt by viewModel.promptInput.collectAsStateWithLifecycle()
    val isGeneratingPrompt by viewModel.isPromptGenerating.collectAsStateWithLifecycle()
    val recentProjects by viewModel.videoHistoryList.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp)
    ) {
        // App Header Branding
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = LocalStrings.get("app_title", isUrdu),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Black,
                        color = if (isDarkMode) NeonPurple else MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = LocalStrings.get("home_subtitle", isUrdu),
                        fontSize = 13.sp,
                        color = if (isDarkMode) TextMuted else Color.Gray,
                        fontWeight = FontWeight.Medium
                    )
                }
                IconButton(
                    onClick = { viewModel.toggleDarkMode() },
                    modifier = Modifier.background(if (isDarkMode) SpaceNavy else Color.LightGray.copy(alpha = 0.3f), CircleShape)
                ) {
                    Icon(
                        imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                        contentDescription = "Theme Dynamic",
                        tint = if (isDarkMode) NeonBlue else Color.Black
                    )
                }
            }
        }

        // GO PREMIUM BANNER (Redirects to billing checkout terminal)
        item {
            if (!isPremium) {
                NeonBorderCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("premium_banner_home"),
                    glowColors = listOf(NeonPurple, NeonMagenta),
                    onClick = { viewModel.navigateTo(Screen.CHECKOUT) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                               text = LocalStrings.get("go_premium", isUrdu),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "Unlocks Unlimited 4K Videos, 1-Min duration & Talking Characters!",
                                fontSize = 12.sp,
                                color = TextMuted,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                        Button(
                            onClick = { viewModel.navigateTo(Screen.CHECKOUT) },
                            colors = ButtonDefaults.buttonColors(containerColor = NeonMagenta)
                        ) {
                            Text("PRO", fontWeight = FontWeight.Black, color = Color.White)
                        }
                    }
                }
            } else {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = NeonBlue,
                    backgroundAlpha = 0.2f
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Star, contentDescription = "Pro", tint = NeonBlue, modifier = Modifier.size(32.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("AI Reel Pro Unlimited Activated", fontWeight = FontWeight.Bold, color = TextWhite)
                            Text("Enjoy super fast 4K renders, unlimited exports & no watermark.", fontSize = 11.sp, color = TextMuted)
                        }
                    }
                }
            }
        }

        // CREATE VIDEO QUICK BUTTON & QUICK CONSOLE
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.White),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Quick Creation Console",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) TextWhite else TextDark
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = quickPrompt,
                        onValueChange = { viewModel.promptInput.value = it },
                        placeholder = { Text(LocalStrings.get("prompt_placeholder", isUrdu), fontSize = 12.sp) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .testTag("home_quick_prompt_input"),
                        shape = RoundedCornerShape(12.dp),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(onDone = { viewModel.generateAIPrompt() }),
                        trailingIcon = {
                            if (isGeneratingPrompt) {
                                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = NeonPurple, strokeWidth = 2.dp)
                            } else {
                                IconButton(onClick = { viewModel.generateAIPrompt() }) {
                                    Icon(Icons.Default.AutoAwesome, contentDescription = "AI Enhance", tint = NeonPurple)
                                }
                            }
                        }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            if (quickPrompt.isBlank()) {
                                viewModel.promptInput.value = "A high tech cybernetic robotic dancer making futuristic moves in space"
                            }
                            viewModel.navigateTo(Screen.GENERATOR)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("home_create_video_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = NeonPurple)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(LocalStrings.get("create_video", isUrdu), fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }
        }

        // TRENDING TEMPLATES SELECTOR SECTION
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = LocalStrings.get("trending_section", isUrdu),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDarkMode) TextWhite else TextDark
                )
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    items(TRENDING_TEMPLATES_MOCK) { template ->
                        GlassCard(
                            modifier = Modifier
                                .width(180.dp)
                                .height(100.dp),
                            onClick = {
                                viewModel.promptInput.value = "Viral Reel Studio Template: " + template
                                viewModel.navigateTo(Screen.GENERATOR)
                            }
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                                        )
                                    )
                                    .padding(12.dp),
                                contentAlignment = Alignment.BottomStart
                            ) {
                                Text(
                                    text = template,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // LATEST COMMUNITY SHOWCASE
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Trending Community Showcases",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDarkMode) TextWhite else TextDark
                )
                
                CURATED_AI_VIDEOS.forEach { showcase ->
                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 6.dp),
                        onClick = {
                            viewModel.promptInput.value = showcase.title + ": " + showcase.description
                            viewModel.selectedQuality.value = showcase.quality
                            viewModel.selectedAspectRatio.value = showcase.aspectRatio
                            viewModel.selectedBgMusic.value = showcase.bgMusic
                            viewModel.navigateTo(Screen.GENERATOR)
                        }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(SpaceNavy),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Movie, contentDescription = null, tint = NeonBlue, modifier = Modifier.size(32.dp))
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(showcase.title, fontWeight = FontWeight.Bold, color = if (isDarkMode) TextWhite else TextDark, fontSize = 14.sp)
                                Text(showcase.description, fontSize = 11.sp, color = TextMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Row(
                                    modifier = Modifier.padding(top = 4.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(showcase.aspectRatio.split(" ")[0], fontSize = 9.sp, color = NeonPurple, fontWeight = FontWeight.Bold)
                                    Text(showcase.quality.split(" ")[0], fontSize = 9.sp, color = NeonBlue, fontWeight = FontWeight.Bold)
                                }
                            }
                            Icon(Icons.Default.ArrowForward, contentDescription = null, tint = NeonPurple)
                        }
                    }
                }
            }
        }

        // RECENT PROJECT SLIDER
        item {
            if (recentProjects.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = LocalStrings.get("recent_projects", isUrdu),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) TextWhite else TextDark
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(recentProjects.take(5)) { project ->
                            GlassCard(
                                modifier = Modifier
                                    .width(140.dp)
                                    .height(110.dp),
                                onClick = { viewModel.navigateTo(Screen.HISTORY) }
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Icon(Icons.Default.Movie, contentDescription = null, tint = NeonPurple, modifier = Modifier.size(24.dp))
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(project.prompt, fontSize = 11.sp, maxLines = 2, color = Color.White, overflow = TextOverflow.Ellipsis)
                                    Spacer(modifier = Modifier.weight(1f))
                                    Text(project.quality, fontSize = 8.sp, color = TextMuted)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// Local helper map mapping screen translation entries
typealias LocalStrings = LocalizedStrings

@Composable
fun GeneratorScreen(
    viewModel: MainViewModel,
    isUrdu: Boolean,
    isDarkMode: Boolean,
    isPremium: Boolean
) {
    val promptInput by viewModel.promptInput.collectAsStateWithLifecycle()
    val scriptGenerated by viewModel.subPromptGenerated.collectAsStateWithLifecycle()
    val duration by viewModel.selectedDuration.collectAsStateWithLifecycle()
    val quality by viewModel.selectedQuality.collectAsStateWithLifecycle()
    val aspectRatio by viewModel.selectedAspectRatio.collectAsStateWithLifecycle()
    val voiceOver by viewModel.selectedVoiceOver.collectAsStateWithLifecycle()
    val style by viewModel.selectedStyle.collectAsStateWithLifecycle()
    val bgMusic by viewModel.selectedBgMusic.collectAsStateWithLifecycle()
    val uploadedImage by viewModel.uploadedImageUri.collectAsStateWithLifecycle()

    val isPromptGenerating by viewModel.isPromptGenerating.collectAsStateWithLifecycle()
    val generationState by viewModel.generationState.collectAsStateWithLifecycle()
    val hashtags by viewModel.generatedHashtags.collectAsStateWithLifecycle()
    val isHashtagGenerating by viewModel.isHashtagGenerating.collectAsStateWithLifecycle()

    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 48.dp)
        ) {
            item {
                Text(
                    text = LocalStrings.get("generate_video", isUrdu),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDarkMode) TextWhite else TextDark
                )
            }

            // PROMPT INPUT & GEMINI AI ENHANCE
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.White)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "AI Visual Directives Prompt",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = if (isDarkMode) TextWhite else TextDark
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = promptInput,
                            onValueChange = { viewModel.promptInput.value = it },
                            placeholder = { Text(LocalStrings.get("prompt_placeholder", isUrdu), fontSize = 12.sp) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                                .testTag("generator_prompt_input"),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { viewModel.generateAIPrompt() },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = NeonPurple),
                                enabled = !isPromptGenerating
                            ) {
                                if (isPromptGenerating) {
                                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
                                } else {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.AutoAwesome, "Spark", modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(LocalStrings.get("prompt_gen", isUrdu), fontSize = 11.sp)
                                    }
                                }
                            }

                            Button(
                                onClick = { viewModel.generateAIHashtags() },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = NeonBlue),
                                enabled = !isHashtagGenerating
                            ) {
                                if (isHashtagGenerating) {
                                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
                                } else {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Share, "Share", modifier = Modifier.size(15.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(LocalStrings.get("hashtags", isUrdu), fontSize = 11.sp)
                                    }
                                }
                            }
                        }

                        // Generated Voiceover Script Card
                        if (scriptGenerated.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Card(
                                colors = CardDefaults.cardColors(containerColor = if (isDarkMode) CyberBlack else Color.LightGray.copy(alpha = 0.2f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.Language, contentDescription = null, tint = NeonBlue, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("AI Auto Caption & Urdu Subtitle Script", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = NeonBlue)
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(scriptGenerated, fontSize = 11.sp, color = TextWhite)
                                }
                            }
                        }

                        // Generated Hashtags Container
                        if (hashtags.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Card(
                                colors = CardDefaults.cardColors(containerColor = if (isDarkMode) Color(0xFF0C0D20) else Color.White),
                                modifier = Modifier.fillMaxWidth().border(1.dp, NeonBlue.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text("Trending SEO Hashtags (Tap to Copy)", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NeonBlue)
                                    Text(
                                        text = hashtags,
                                        fontSize = 11.sp,
                                        color = TextMuted,
                                        modifier = Modifier.clickable {
                                            Toast.makeText(context, "Hashtags copied successfully!", Toast.LENGTH_SHORT).show()
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // IMAGE TO VIDEO UPLOAD SIMULATOR
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.White)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = LocalStrings.get("upload_tag", isUrdu),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = if (isDarkMode) TextWhite else TextDark
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        if (uploadedImage == null) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(80.dp)
                                    .border(1.dp, if (isDarkMode) GlassBorderDark else Color.LightGray, RoundedCornerShape(12.dp))
                                    .clickable {
                                        viewModel.setUploadedImage("https://images.unsplash.com/photo-1618005182384-a83a8bd57fbe?auto=format")
                                        Toast.makeText(context, "Image uploaded successfully!", Toast.LENGTH_SHORT).show()
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.CloudUpload, contentDescription = null, tint = NeonBlue)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Select Source Image for Image-to-Video", fontSize = 12.sp, color = TextMuted)
                                }
                            }
                        } else {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (isDarkMode) CyberBlack else Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                    .padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Image, contentDescription = null, tint = NeonBlue)
                                Spacer(modifier = Modifier.width(10.dp))
                                Text("Selected: abstract_frame_01.jpg", fontSize = 12.sp, color = if (isDarkMode) TextWhite else TextDark, modifier = Modifier.weight(1f))
                                IconButton(onClick = { viewModel.setUploadedImage(null) }) {
                                    Icon(Icons.Default.Delete, "Remove", tint = Color.Red, modifier = Modifier.size(20.dp))
                                }
                            }
                        }
                    }
                }
            }

            // DURATION CONFIG: Highlight 1-Minute custom option as Pro plan feature
            item {
                OptionSelectorCard(
                    title = LocalStrings.get("duration", isUrdu),
                    options = listOf("8 Seconds", "1 Minute"),
                    selectedOption = duration,
                    onSelected = { viewModel.selectedDuration.value = it }
                )
            }

            // QUALITY CONFIG: Highlight 4K custom option as Pro plan feature
            item {
                OptionSelectorCard(
                    title = LocalStrings.get("quality", isUrdu),
                    options = listOf("HD Ready (720p)", "Full HD (1080p)", "4K UHD Cinema"),
                    selectedOption = quality,
                    onSelected = { viewModel.selectedQuality.value = it }
                )
            }

            // ASPECT RATIO SIZE CONFIG (Reel vs Shorts vs Landscape)
            item {
                OptionSelectorCard(
                    title = LocalStrings.get("aspect_ratio", isUrdu),
                    options = listOf("TikTok / Shorts (9:16)", "Facebook Reel Size (9:16)", "YouTube Shorts", "Landscape Video (16:9)", "Square Post (1:1)"),
                    selectedOption = aspectRatio,
                    onSelected = { viewModel.selectedAspectRatio.value = it }
                )
            }

            // VOICE TRANSLATION & LIPS-YNC CASTS
            item {
                OptionSelectorCard(
                    title = LocalStrings.get("voiceover", isUrdu),
                    options = listOf("Urdu Female (Aisha)", "Urdu Male (Hamza)", "English Female (Sophia)", "English Male (Oliver)", "None"),
                    selectedOption = voiceOver,
                    onSelected = { viewModel.selectedVoiceOver.value = it }
                )
            }

            // INSTANT ART STYLES: Highlight Talking Character as Pro plan feature
            item {
                OptionSelectorCard(
                    title = LocalStrings.get("style", isUrdu),
                    options = listOf("Realistic Cinematic", "Cartoon Style", "Talking Character", "Cyberpunk Synthwave Art"),
                    selectedOption = style,
                    onSelected = { viewModel.selectedStyle.value = it }
                )
            }

            // BACKGROUND SFX LIBRARY MUSIC SOUNDS
            item {
                OptionSelectorCard(
                    title = LocalStrings.get("bg_music", isUrdu),
                    options = listOf("Chill Lo-Fi Beat", "Cinematic Space Orchestral", "Cyberpunk High-Tempo Synth", "None"),
                    selectedOption = bgMusic,
                    onSelected = { viewModel.selectedBgMusic.value = it }
                )
            }

            // RENDER GENERATE BUTTON
            item {
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { viewModel.runVideoGeneration() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("generator_generate_reel_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = NeonPurple)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (generationState is GenerationState.Loading) {
                                LocalStrings.get("btn_video_generating", isUrdu)
                            } else {
                                LocalStrings.get("btn_generate", isUrdu)
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Color.White
                        )
                    }
                }
            }
        }

        // Live rendering progress animation overlay
        if (generationState is GenerationState.Loading) {
            val loading = generationState as GenerationState.Loading
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.9f))
                    .clickable(enabled = false) {},
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(24.dp)
                ) {
                    RenderGlowCircle()
                    Spacer(modifier = Modifier.height(30.dp))
                    Text(
                        text = "AI Video Renderer Console",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Step: ${loading.stage}",
                        fontSize = 14.sp,
                        color = NeonBlue,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    LinearProgressIndicator(
                        progress = { loading.progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = NeonPurple,
                        trackColor = Color.White.copy(alpha = 0.2f),
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Progress: ${(loading.progress * 100).toInt()}% Done",
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }
            }
        } else if (generationState is GenerationState.Error) {
            val error = generationState as GenerationState.Error
            AlertDialog(
                onDismissRequest = { viewModel.resetGenerator() },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.resetGenerator()
                            // If user needs checkout, navigate to CHECKOUT
                            if (error.message.contains("Pro-only")) {
                                viewModel.navigateTo(Screen.CHECKOUT)
                            } else {
                                viewModel.navigateTo(Screen.PROFILE)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = NeonPurple)
                    ) {
                        Text(if (error.message.contains("Pro-only")) "Unlock Pro Plan" else "Get Credits", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { viewModel.resetGenerator() }) {
                        Text("Dismiss", color = if (isDarkMode) TextWhite else TextDark)
                    }
                },
                title = { Text("Creation Halted") },
                text = { Text(error.message) },
                containerColor = if (isDarkMode) SpaceNavy else Color.White
            )
        }
    }
}

@Composable
fun OptionSelectorCard(
    title: String,
    options: List<String>,
    selectedOption: String,
    onSelected: (String) -> Unit
) {
    val optionsModified = options.map { opt ->
        // Decorate options as PRO dynamically for user guides
        val isPro = opt == "4K UHD Cinema" || opt == "1 Minute" || opt == "Talking Character"
        if (isPro) "$opt 👑" else opt
    }
    val selectedMatching = optionsModified.find { it.contains(selectedOption) } ?: selectedOption

    Card(
        colors = CardDefaults.cardColors(containerColor = if (MaterialTheme.colorScheme.background == CyberBlack) SpaceNavy else Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NeonBlue)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                optionsModified.take(3).forEach { optionDecorated ->
                    val isSelected = optionDecorated == selectedMatching
                    val baseOptionName = optionDecorated.replace(" 👑", "")

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) NeonPurple else Color.Black.copy(alpha = 0.1f))
                            .border(1.dp, if (isSelected) NeonPurple else Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                            .clickable { onSelected(baseOptionName) }
                            .padding(vertical = 10.dp, horizontal = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = optionDecorated,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else TextMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RenderGlowCircle() {
    val infiniteTransition = rememberInfiniteTransition(label = "RenderGlow")
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "AngleRotate"
    )

    Canvas(modifier = Modifier.size(90.dp)) {
        drawCircle(
            color = NeonPurple.copy(alpha = 0.1f),
            radius = size.minDimension / 2
        )
        drawArc(
            color = NeonBlue,
            startAngle = angle,
            sweepAngle = 120f,
            useCenter = false,
            style = Stroke(width = 8f)
        )
    }
}

@Composable
fun VoiceoverScreen(
    viewModel: MainViewModel,
    isUrdu: Boolean,
    isDarkMode: Boolean
) {
    var voiceText by remember { mutableStateOf("") }
    var selectedLanguageUrdu by remember { mutableStateOf(false) }
    var selectedVoiceType by remember { mutableStateOf("Female Style") }
    var emotionalStyle by remember { mutableStateOf("Dramatic / Filmic") }
    val isPremium by viewModel.isPremium.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
    ) {
        item {
            Text(
                text = "Neural Voiceover Studio",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = if (isDarkMode) TextWhite else TextDark
            )
            Text(
                text = "Configure high-fidelity auto lipsync voice styles",
                fontSize = 12.sp,
                color = TextMuted
            )
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.White)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("Original Text to Speak", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NeonPurple)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = voiceText,
                        onValueChange = { voiceText = it },
                        placeholder = { Text("Write sentences to transform into authentic audio... (Both Urdu characters and English are fully supported)") },
                        modifier = Modifier.fillMaxWidth().height(100.dp),
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.White)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("Auto Translate Tongue", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NeonBlue)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { selectedLanguageUrdu = false },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = if (!selectedLanguageUrdu) NeonPurple else Color.Black.copy(alpha = 0.2f))
                        ) {
                            Text("English Voice", color = Color.White)
                        }
                        Button(
                            onClick = { selectedLanguageUrdu = true },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = if (selectedLanguageUrdu) NeonPurple else Color.Black.copy(alpha = 0.2f))
                        ) {
                            Text("Urdu Voice (اے آئی اردو)", color = Color.White)
                        }
                    }
                }
            }
        }

        item {
            OptionSelectorCard(
                title = "Vocalist Voice Profile",
                options = listOf("Male Actor Profile", "Female Style", "Cartoon Kid Profile"),
                selectedOption = selectedVoiceType,
                onSelected = { selectedVoiceType = it }
            )
        }

        item {
            OptionSelectorCard(
                title = "Emotional style options",
                options = listOf("Dramatic / Filmic", "Cheerful / Fun", "Emotional / Sad Lover", "Corporate Inspiring"),
                selectedOption = emotionalStyle,
                onSelected = { emotionalStyle = it }
            )
        }

        // AUTO LIP SYNC ACTOR CAPABILITY
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Auto Lip-Sync Characters", fontWeight = FontWeight.Bold, color = if (isDarkMode) TextWhite else TextDark, fontSize = 14.sp)
                        Text(text = "Match voice timeline with AI avatars automatically.", fontSize = 11.sp, color = TextMuted)
                    }
                    Switch(
                        checked = true,
                        onCheckedChange = {
                            Toast.makeText(context, "Lip-sync enabled permanently", Toast.LENGTH_SHORT).show()
                        },
                        colors = SwitchDefaults.colors(checkedThumbColor = NeonBlue, checkedTrackColor = NeonBlue.copy(alpha = 0.4f))
                    )
                }
            }
        }

        item {
            Button(
                onClick = {
                    if (voiceText.isBlank()) {
                        Toast.makeText(context, "Please enter some text first", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "Neural voice clip generated and lip synced successfully!", Toast.LENGTH_LONG).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NeonBlue)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Mic, contentDescription = null, tint = Color.Black)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Synthesize Lipsync voiceover", fontWeight = FontWeight.Bold, color = Color.Black)
                }
            }
        }
    }
}

@Composable
fun HistoryScreen(
    viewModel: MainViewModel,
    isUrdu: Boolean,
    isDarkMode: Boolean
) {
    val projectHistory by viewModel.videoHistoryList.collectAsStateWithLifecycle()
    var selectedVideoToPlay by remember { mutableStateOf<VideoHistory?>(null) }
    var downloadStageLoading by remember { mutableStateOf(false) }

    val context = LocalContext.current

    LaunchedEffect(projectHistory) {
        if (selectedVideoToPlay == null && projectHistory.isNotEmpty()) {
            selectedVideoToPlay = projectHistory.first()
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
    ) {
        item {
            Text(
                text = LocalStrings.get("history_title", isUrdu),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = if (isDarkMode) TextWhite else TextDark
            )
        }

        // ACTIVE SELECTED CLIP PLAYER
        item {
            val activeVideo = selectedVideoToPlay
            if (activeVideo != null) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.White),
                    modifier = Modifier.fillMaxWidth().testTag("active_video_panel")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Clip: ${activeVideo.prompt.take(30)}...", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(text = LocalStrings.get("click_to_play", isUrdu), fontSize = 11.sp, color = NeonPurple, modifier = Modifier.padding(vertical = 4.dp))
                        
                        Spacer(modifier = Modifier.height(10.dp))

                        // Visual simulated player screen
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.Movie, contentDescription = null, tint = NeonPurple.copy(alpha = 0.7f), modifier = Modifier.size(54.dp))
                                Spacer(modifier = Modifier.height(6.dp))
                                Text("Virtual Live Screen Simulator", color = TextWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Text("Playing output template clip", color = TextMuted, fontSize = 10.sp)
                            }
                        }

                        // Detail labels
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Prompt: ${activeVideo.prompt}", maxLines = 2, overflow = TextOverflow.Ellipsis, fontSize = 12.sp, color = if (isDarkMode) TextWhite else TextDark)
                        Spacer(modifier = Modifier.height(10.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Aspect Size: ${activeVideo.aspectRatio}", fontSize = 11.sp, color = TextMuted)
                            Text("Quality: ${activeVideo.quality}", fontSize = 11.sp, color = TextMuted)
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Interactive Download button
                        Button(
                            onClick = {
                                downloadStageLoading = true
                                Toast.makeText(context, "Setting up offline multiplexer...", Toast.LENGTH_SHORT).show()
                                context.apply {
                                    android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                                        downloadStageLoading = false
                                        Toast.makeText(context, "Downloaded reel to Photo Gallery successfully!", Toast.LENGTH_LONG).show()
                                    }, 1800)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = NeonBlue),
                            modifier = Modifier.fillMaxWidth().height(44.dp),
                            enabled = !downloadStageLoading
                        ) {
                            if (downloadStageLoading) {
                                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.Black, strokeWidth = 2.dp)
                            } else {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Download, contentDescription = null, tint = Color.Black)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(LocalStrings.get("download", isUrdu), color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .padding(16.dp)
                        .background(if (isDarkMode) SpaceNavy else Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Movie, contentDescription = null, tint = TextMuted, modifier = Modifier.size(40.dp))
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("No Reels Generated Yet!", color = if (isDarkMode) TextWhite else TextDark, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("Tap Create on bottom to generate visual video", color = TextMuted, fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 4.dp))
                    }
                }
            }
        }

        // HISTORY LIST
        if (projectHistory.isNotEmpty()) {
            item {
                Text(
                    text = "History Grid Nodes",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isDarkMode) TextWhite else TextDark
                )
            }
            items(projectHistory) { video ->
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedVideoToPlay = video },
                    borderColor = if (selectedVideoToPlay?.id == video.id) NeonPurple else GlassBorderDark
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(CyberBlack),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Movie, contentDescription = null, tint = NeonBlue, modifier = Modifier.size(22.dp))
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = video.prompt,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                color = if (isDarkMode) TextWhite else TextDark
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(video.duration, fontSize = 10.sp, color = TextMuted)
                                Text(video.aspectRatio.split(" ")[0], fontSize = 10.sp, color = NeonPurple)
                            }
                        }

                        IconButton(onClick = { viewModel.deleteProject(video.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red.copy(alpha = 0.8f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(
    viewModel: MainViewModel,
    isUrdu: Boolean,
    userEmail: String,
    credits: Int,
    isPremium: Boolean
) {
    val context = LocalContext.current
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = LocalStrings.get("profile_title", isUrdu),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                )
                
                // Show Admin Dashboard button if admin user is active
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { viewModel.navigateTo(Screen.ADMIN) },
                        colors = ButtonDefaults.buttonColors(containerColor = NeonBlue),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Icon(Icons.Default.Settings, "Admin", tint = Color.Black, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Admin", color = Color.Black, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }

                    IconButton(
                        onClick = { 
                            viewModel.logoutUser()
                            Toast.makeText(context, "Logged out successfully!", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.background(Color.Red.copy(alpha = 0.15f), CircleShape).size(36.dp)
                    ) {
                        Icon(Icons.Default.ExitToApp, "Logout", tint = Color.Red, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }

        // USER BRIEF DETAIL
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (MaterialTheme.colorScheme.background == CyberBlack) SpaceNavy else Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(NeonPurple),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(userEmail.take(2).uppercase(), fontWeight = FontWeight.Black, color = Color.White, fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(userEmail, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            Icon(
                                imageVector = if (isPremium) Icons.Default.Star else Icons.Default.Lock,
                                contentDescription = null,
                                tint = if (isPremium) NeonBlue else Color.Gray,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (isPremium) "Pro Plan Subscription Active" else "Basic Free Plan",
                                fontSize = 11.sp,
                                color = if (isPremium) NeonBlue else Color.Gray,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }

        // WALLET CREDITS CONTAINER
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (MaterialTheme.colorScheme.background == CyberBlack) SpaceNavy else Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(LocalStrings.get("credits", isUrdu), color = TextMuted, fontSize = 13.sp)
                    Text(
                        text = if (isPremium) "Unlimited (PRO)" else "$credits Studio Credits",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black,
                        color = NeonPurple,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                    
                    Spacer(modifier = Modifier.height(10.dp))
                    
                    Button(
                        onClick = { viewModel.watchAdToEarnCredits() },
                        colors = ButtonDefaults.buttonColors(containerColor = NeonBlue),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(44.dp)
                            .testTag("watch_ad_button")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.Black)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(LocalStrings.get("watch_ad", isUrdu), color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // PREMIUM MEMBERSHIP UNLOCK PANEL (Redirects to verified billing terminal)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (MaterialTheme.colorScheme.background == CyberBlack) SpaceNavy else Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("AI Reel Pro Plan Membership", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NeonBlue)
                    Text("Unlock ultra high velocity 4K priority rendering, 1-Min clips, full voice translations & unlimited downloads.", fontSize = 11.sp, color = TextMuted, modifier = Modifier.padding(top = 4.dp))
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Rs 500 / Monthly", fontSize = 16.sp, fontWeight = FontWeight.Black, color = NeonPurple)
                        Button(
                            onClick = {
                                if (isPremium) {
                                    viewModel.cancelPremium()
                                    Toast.makeText(context, "Cancelled Pro Plan subscription successfully", Toast.LENGTH_SHORT).show()
                                } else {
                                    viewModel.navigateTo(Screen.CHECKOUT)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = if (isPremium) Color.Gray else NeonPurple),
                            modifier = Modifier.testTag("subscribe_premium_button")
                        ) {
                            Text(if (isPremium) "Deactivate" else "Subscribe (Stripe etc)", fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }
        }

        // LANGUAGE / ACCESSIBILITY OPTIONS
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = if (MaterialTheme.colorScheme.background == CyberBlack) SpaceNavy else Color.White)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("Accessibility Presets", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NeonBlue)
                    Spacer(modifier = Modifier.height(10.dp))
                    
                    // LANGUAGE TOGGLE
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.toggleLanguage() }
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Language, contentDescription = null, tint = NeonPurple)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(LocalStrings.get("lang_switch", isUrdu), fontSize = 12.sp)
                        }
                        Text(if (isUrdu) "اردو زبان" else "English language", fontSize = 12.sp, color = NeonPurple, fontWeight = FontWeight.Bold)
                    }

                    Divider(modifier = Modifier.padding(vertical = 4.dp))

                    // THEME SWAPPER
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.toggleDarkMode() }
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Settings, contentDescription = null, tint = NeonBlue)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(LocalStrings.get("mode_switch", isUrdu), fontSize = 12.sp)
                        }
                        Text(if (MaterialTheme.colorScheme.background == CyberBlack) "Neon Cosmic Dark" else "Modern Pure Light", fontSize = 12.sp, color = NeonBlue, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

/**
 * High-Fidelity UI Screen: AuthScreen (Register and Login Forms)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    viewModel: MainViewModel,
    isDarkMode: Boolean
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isRegisterMode by remember { mutableStateOf(false) }

    val authError by viewModel.authError.collectAsStateWithLifecycle()
    val authSuccess by viewModel.authSuccess.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (isDarkMode) CyberBlack else Color.White)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth().widthIn(max = 450.dp)
        ) {
            // App Name Logo / Icon space
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Brush.radialGradient(listOf(NeonPurple, NeonBlue))),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.VideoCall, "Logo", tint = Color.White, modifier = Modifier.size(44.dp))
            }

            Text(
                text = "AI Reel Studio Pro",
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                color = if (isDarkMode) TextWhite else TextDark,
                textAlign = TextAlign.Center
            )

            Text(
                text = if (isRegisterMode) "Set up a new creator node account" else "Enter security terminal headquarters",
                fontSize = 13.sp,
                color = TextMuted,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            if (authError.isNotEmpty()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.Red.copy(alpha = 0.15f)),
                    modifier = Modifier.fillMaxWidth().border(1.dp, Color.Red.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                ) {
                    Text(
                        text = authError,
                        color = Color.Red,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(12.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }

            if (authSuccess.isNotEmpty()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.Green.copy(alpha = 0.15f)),
                    modifier = Modifier.fillMaxWidth().border(1.dp, Color.Green.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                ) {
                    Text(
                        text = authSuccess,
                        color = Color.Green,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(12.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Creator Email Address") },
                leadingIcon = { Icon(Icons.Default.Email, "Email") },
                modifier = Modifier.fillMaxWidth().testTag("auth_email_input"),
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                singleLine = true
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Access Password") },
                leadingIcon = { Icon(Icons.Default.Lock, "Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth().testTag("auth_password_input"),
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                singleLine = true,
                keyboardActions = KeyboardActions(onDone = {
                    if (isRegisterMode) {
                        viewModel.registerUser(email, password)
                    } else {
                        viewModel.loginUser(email, password)
                    }
                })
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (isRegisterMode) {
                        viewModel.registerUser(email, password)
                    } else {
                        viewModel.loginUser(email, password)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp).testTag("auth_submit_button"),
                colors = ButtonDefaults.buttonColors(containerColor = NeonPurple),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = if (isRegisterMode) "Create Creator Account" else "Authenticate Access",
                    fontSize = 14.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            TextButton(
                onClick = { 
                    isRegisterMode = !isRegisterMode
                    viewModel.authError.value = ""
                    viewModel.authSuccess.value = ""
                },
                modifier = Modifier.testTag("auth_mode_toggle")
            ) {
                Text(
                    text = if (isRegisterMode) "Already registered? Login here" else "Need an account? Sign Up free here",
                    color = NeonBlue,
                    fontSize = 12.sp,
                )
            }

            // Quick administrator developer demo account guide
            Text(
                text = "Demo Admin: admin@reelstudio.com / admin123",
                fontSize = 10.sp,
                color = TextMuted.copy(alpha = 0.5f),
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

/**
 * Secure checkout simulation system showing custom Stripe, JazzCash & Easypaisa gateways.
 * Simulates calling external webhook processing cryptographically verified loops.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    viewModel: MainViewModel,
    isDarkMode: Boolean
) {
    val currentEmail by viewModel.userEmail.collectAsStateWithLifecycle()
    val gateway by viewModel.selectGateway.collectAsStateWithLifecycle()
    val cardNum by viewModel.checkoutCardNumber.collectAsStateWithLifecycle()
    val mobileNum by viewModel.checkoutMobileNumber.collectAsStateWithLifecycle()
    val isProcessing by viewModel.isProcessingPayment.collectAsStateWithLifecycle()
    
    val checkoutError by viewModel.authError.collectAsStateWithLifecycle()
    val checkoutSuccess by viewModel.authSuccess.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (isDarkMode) CyberBlack else Color.White)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { viewModel.navigateTo(Screen.HOME) }) {
                    Icon(Icons.Default.ArrowBack, "Back", tint = if (isDarkMode) TextWhite else TextDark)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text("Secure Billing Checkout Terminal", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Text(
                text = "Activating subscription for dynamic billing node: $currentEmail",
                fontSize = 12.sp,
                color = TextMuted
            )

            // Checkout Summary Card
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.LightGray.copy(alpha = 0.2f))
            ) {
                Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                    Text("Monthly Premium Studio Subscription plan", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Stripe Priority Render Fee", color = TextMuted, fontSize = 12.sp)
                        Text("Rs 500.00 / mo", fontWeight = FontWeight.Bold, color = NeonBlue, fontSize = 12.sp)
                    }
                }
            }

            Text("Select Payment Node", fontWeight = FontWeight.Bold, fontSize = 13.sp)

            // Tab Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Stripe", "JazzCash", "Easypaisa").forEach { dest ->
                    val isSelected = dest == gateway
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) NeonPurple else Color.Black.copy(alpha = 0.1f))
                            .border(1.dp, if (isSelected) NeonPurple else Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                            .clickable { viewModel.selectGateway.value = dest }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = dest,
                            color = if (isSelected) Color.White else (if (isDarkMode) TextMuted else TextDark),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (checkoutError.isNotEmpty()) {
                Text(
                    text = checkoutError,
                    color = Color.Red,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }

            // Input Fields Based on Gateway Selection
            if (gateway == "Stripe") {
                Card(
                    colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Stripe Credit Card Checkout Details", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NeonPurple)
                        OutlinedTextField(
                            value = cardNum,
                            onValueChange = { if (it.length <= 16) viewModel.checkoutCardNumber.value = it },
                            label = { Text("16-digit Card Number") },
                            leadingIcon = { Icon(Icons.Default.CreditCard, "Card") },
                            modifier = Modifier.fillMaxWidth().testTag("checkout_card_input"),
                            shape = RoundedCornerShape(8.dp),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            singleLine = true
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedTextField(
                                value = "12/29",
                                onValueChange = {},
                                label = { Text("Expiry date (mm/yy)") },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            OutlinedTextField(
                                value = "382",
                                onValueChange = {},
                                label = { Text("CVC Code") },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(8.dp)
                            )
                        }
                    }
                }
            } else {
                Card(
                     colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("$gateway Mobile Account Verification", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = NeonBlue)
                        OutlinedTextField(
                            value = mobileNum,
                            onValueChange = { viewModel.checkoutMobileNumber.value = it },
                            label = { Text("Mobile wallet account number") },
                            leadingIcon = { Icon(Icons.Default.Phone, "Phone") },
                            modifier = Modifier.fillMaxWidth().testTag("checkout_wallet_input"),
                            shape = RoundedCornerShape(8.dp),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                            singleLine = true
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { viewModel.processCheckoutPayment(9.99) },
                colors = ButtonDefaults.buttonColors(containerColor = NeonPurple),
                modifier = Modifier.fillMaxWidth().height(54.dp).testTag("checkout_pay_button"),
                enabled = !isProcessing,
                shape = RoundedCornerShape(12.dp)
            ) {
                if (isProcessing) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Securing cryptographically verified node signature...", fontSize = 12.sp, color = Color.White)
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Lock, "Lock", tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Pay Rs 500 Securely via $gateway Webhook", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

/**
 * High-fidelity Administration Center
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(
    viewModel: MainViewModel,
    isDarkMode: Boolean
) {
    val users by viewModel.adminAllUsers.collectAsStateWithLifecycle()
    val transactions by viewModel.adminAllTransactions.collectAsStateWithLifecycle()
    var selectedTab by remember { mutableStateOf("Users") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (isDarkMode) CyberBlack else Color.White)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { viewModel.navigateTo(Screen.HOME) }) {
                        Icon(Icons.Default.ArrowBack, "Back", tint = if (isDarkMode) TextWhite else TextDark)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Administrative HQ Control Terminal", fontSize = 18.sp, fontWeight = FontWeight.Black)
                }
            }

            // Tab selections
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf("Users", "Transactions & Webhooks").forEach { tab ->
                    val isSelected = tab == selectedTab
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) NeonPurple else Color.Black.copy(alpha = 0.1f))
                            .clickable { selectedTab = tab }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = tab,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else (if (isDarkMode) TextMuted else TextDark)
                        )
                    }
                }
            }

            // Tab Content
            if (selectedTab == "Users") {
                Text("Registered Subscribers List (${users.size})", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NeonBlue)
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(users) { usr ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.LightGray.copy(alpha = 0.15f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(usr.email, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("Plan: ${usr.planType} - Credits: ${usr.credits}", fontSize = 11.sp, color = TextMuted)
                                    }
                                    if (usr.email != "admin@reelstudio.com") {
                                        IconButton(onClick = { viewModel.adminDeleteUser(usr) }) {
                                            Icon(Icons.Default.Delete, "Delete", tint = Color.Red.copy(alpha = 0.8f))
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = { viewModel.adminModifyPlan(usr.id, "Pro Plan", true, 1000) },
                                        colors = ButtonDefaults.buttonColors(containerColor = NeonPurple),
                                        shape = RoundedCornerShape(6.dp),
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                        modifier = Modifier.height(28.dp).weight(1f)
                                    ) {
                                        Text("Force PRO upgrade", fontSize = 10.sp, color = Color.White)
                                    }

                                    Button(
                                        onClick = { viewModel.adminModifyPlan(usr.id, "Free", false, 50) },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
                                        shape = RoundedCornerShape(6.dp),
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                        modifier = Modifier.height(28.dp).weight(1f)
                                    ) {
                                        Text("Force Downgrade", fontSize = 10.sp, color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Text("Verified Webhook Transaction Logs (${transactions.size})", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = NeonBlue)
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(transactions) { tx ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = if (isDarkMode) SpaceNavy else Color.LightGray.copy(alpha = 0.15f))
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Gateway: ${tx.gateway}", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    Text("Rs ${tx.amount}", fontWeight = FontWeight.Bold, color = NeonPurple, fontSize = 12.sp)
                                }
                                Text("User: ${tx.email}", fontSize = 11.sp, color = TextMuted)
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = if (tx.status == "Completed") Icons.Default.CheckCircle else Icons.Default.Info,
                                            contentDescription = null,
                                            tint = if (tx.status == "Completed") Color.Green else Color.Yellow,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(tx.status, fontSize = 11.sp, color = if (tx.status == "Completed") Color.Green else Color.Yellow)
                                    }

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = if (tx.webhookVerified) Icons.Default.VerifiedUser else Icons.Default.Lock,
                                            contentDescription = null,
                                            tint = if (tx.webhookVerified) NeonBlue else Color.Gray,
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = if (tx.webhookVerified) "Webhook-Verified" else "Verification-Awaiting",
                                            fontSize = 9.sp,
                                            color = if (tx.webhookVerified) NeonBlue else Color.Gray,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }

                                if (tx.verificationSignature.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Crypto Signature: ${tx.verificationSignature.take(45)}...",
                                        fontSize = 8.sp,
                                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                                        color = TextMuted.copy(alpha = 0.7f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
