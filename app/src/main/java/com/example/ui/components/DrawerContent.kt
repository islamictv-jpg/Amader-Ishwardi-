package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DrawerContent(
    onNavigate: (String) -> Unit,
    onCloseDrawer: () -> Unit
) {
    var showAdminPassDialog by remember { mutableStateOf(false) }
    var passwordInput by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf(false) }

    ModalDrawerSheet(
        modifier = Modifier.width(300.dp),
        drawerContainerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            // Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    modifier = Modifier.size(72.dp),
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.LocationCity,
                            contentDescription = null,
                            modifier = Modifier.size(40.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "আমাদের ঈশ্বরদী",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "শহরের সকল প্রয়োজনীয় তথ্য এক জায়গায়",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Divider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(16.dp))

            // Menu items
            DrawerMenuItem(
                icon = Icons.Default.Home,
                title = "হোম",
                onClick = { onNavigate("home"); onCloseDrawer() }
            )
            DrawerMenuItem(
                icon = Icons.Default.Info,
                title = "আমাদের সম্পর্কে",
                onClick = { onNavigate("about"); onCloseDrawer() }
            )
            DrawerMenuItem(
                icon = Icons.Default.Phone,
                title = "যোগাযোগ",
                onClick = { onNavigate("contact"); onCloseDrawer() }
            )
            DrawerMenuItem(
                icon = Icons.Default.Search,
                title = "সার্চ করুন",
                onClick = { onNavigate("search"); onCloseDrawer() }
            )
            DrawerMenuItem(
                icon = Icons.Default.Lock,
                title = "গোপনীয়তা নীতি (Privacy Policy)",
                onClick = { onNavigate("privacy"); onCloseDrawer() }
            )

            Spacer(modifier = Modifier.weight(1f))

            // Admin Panel option at the VERY BOTTOM of sidebar
            Button(
                onClick = { showAdminPassDialog = true },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Icon(imageVector = Icons.Default.AdminPanelSettings, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("অ্যাডমিন প্যানেল", fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "CREATE By ABIR",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }

    if (showAdminPassDialog) {
        AlertDialog(
            onDismissRequest = { showAdminPassDialog = false },
            title = { Text("অ্যাডমিন প্যানেল প্রবেশ") },
            text = {
                Column {
                    Text("গোপন পাসওয়ার্ড দিয়ে প্রবেশ করুন:")
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = passwordInput,
                        onValueChange = { passwordInput = it; loginError = false },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        isError = loginError,
                        placeholder = { Text("পাসওয়ার্ড লিখুন...") }
                    )
                    if (loginError) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("ভুল পাসওয়ার্ড!", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (passwordInput == "256%ABir@") {
                        showAdminPassDialog = false
                        passwordInput = ""
                        onCloseDrawer()
                        onNavigate("admin")
                    } else {
                        loginError = true
                    }
                }) {
                    Text("প্রবেশ")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAdminPassDialog = false }) {
                    Text("বাতিল")
                }
            }
        )
    }
}

@Composable
fun DrawerMenuItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
