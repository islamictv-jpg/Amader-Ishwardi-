package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.DrawerContent
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDarkMode by remember { mutableStateOf(false) }

            MyApplicationTheme(darkTheme = isDarkMode) {
                var selectedTab by remember { mutableIntStateOf(0) }
                var isAdminView by remember { mutableStateOf(false) }
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                var currentSubScreen by remember { mutableStateOf<String?>(null) }

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        DrawerContent(
                            onNavigate = { route ->
                                when (route) {
                                    "home" -> { selectedTab = 0; currentSubScreen = null; isAdminView = false }
                                    "about" -> { currentSubScreen = "about"; isAdminView = false }
                                    "contact" -> { currentSubScreen = "contact"; isAdminView = false }
                                    "search" -> { selectedTab = 2; currentSubScreen = null; isAdminView = false }
                                    "privacy" -> { currentSubScreen = "privacy"; isAdminView = false }
                                    "admin" -> { isAdminView = true }
                                }
                            },
                            onCloseDrawer = {
                                scope.launch { drawerState.close() }
                            }
                        )
                    }
                ) {
                    if (isAdminView) {
                        AdminDashboardScreen(
                            onLogout = { isAdminView = false }
                        )
                    } else {
                        Scaffold(
                            modifier = Modifier.fillMaxSize(),
                            bottomBar = {
                                NavigationBar(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 8.dp
                                ) {
                                    val items = listOf(
                                        Triple(0, "হোম", Icons.Default.Home),
                                        Triple(1, "জরুরি", Icons.Default.PhoneInTalk),
                                        Triple(2, "সার্চ", Icons.Default.Search),
                                        Triple(3, "উপজেলা", Icons.Default.LocationCity),
                                        Triple(4, "প্রোফাইল", Icons.Default.Person)
                                    )

                                    items.forEach { (index, label, icon) ->
                                        NavigationBarItem(
                                            icon = { Icon(imageVector = icon, contentDescription = label) },
                                            label = { Text(label) },
                                            selected = selectedTab == index && currentSubScreen == null,
                                            onClick = {
                                                selectedTab = index
                                                currentSubScreen = null
                                            },
                                            colors = NavigationBarItemDefaults.colors(
                                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        )
                                    }
                                }
                            }
                        ) { innerPadding ->
                            Box(modifier = Modifier.padding(innerPadding)) {
                                if (currentSubScreen != null) {
                                    when (currentSubScreen) {
                                        "about" -> SubPageInfoView(
                                            title = "আমাদের সম্পর্কে",
                                            content = "আমাদের ঈশ্বরদী পোর্টালটি এলাকার সাধারণ মানুষ ও প্রবাসীদের সুবিধার্থে তৈরি একটি একক ডিজিটাল প্ল্যাটফর্ম। এখানে ডাক্তারের সিরিয়াল, হাসপাতাল, অ্যাম্বুলেন্স, বাস ও ট্রেনের সময়সূচি থেকে শুরু করে সকল দরকারি তথ্য সহজে পাওয়া যায়।\n\nCREATE By ABIR"
                                        ) { currentSubScreen = null }
                                        "contact" -> SubPageInfoView(
                                            title = "যোগাযোগ",
                                            content = "কর্তৃপক্ষের সাথে যোগাযোগের জন্য:\nইমেইল: support@ishwardiportal.com\nমোবাইল: 01711223344\nঠিকানা: ঈশ্বরদী পৌরসভা, পাবনা।"
                                        ) { currentSubScreen = null }
                                        "privacy" -> SubPageInfoView(
                                            title = "গোপনীয়তা নীতি (Privacy Policy)",
                                            content = "আমরা আপনার প্রদানকৃত তথ্যের গোপনীয়তা রক্ষা করি। ব্যবহারকারীদের দেওয়া তথ্য শুধুমাত্র সেবামূলক কাজে ব্যবহার করা হয় এবং তৃতীয় কারো কাছে হস্তান্তর করা হয় না।"
                                        ) { currentSubScreen = null }
                                    }
                                } else {
                                    when (selectedTab) {
                                        0 -> HomeScreen(
                                            isDarkMode = isDarkMode,
                                            onToggleTheme = { isDarkMode = !isDarkMode },
                                            onOpenDrawer = { scope.launch { drawerState.open() } },
                                            onNavigateTab = { tab -> selectedTab = tab }
                                        )
                                        1 -> EmergencyScreen()
                                        2 -> SearchScreen()
                                        3 -> AreaScreen()
                                        4 -> ProfileScreen(
                                            onAdminLoginSuccess = { isAdminView = true }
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
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubPageInfoView(
    title: String,
    content: String,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "পেছনে")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = content,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 24.sp
                        )
                    }
                }
            }
        }
    }
}
