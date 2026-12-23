package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CityRepository
import com.example.model.CategoryItem
import com.example.model.ServiceEntry

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    onLogout: () -> Unit
) {
    val categories = CityRepository.categories
    var selectedCategory by remember { mutableStateOf(categories.first()) }
    var entriesMap = remember { mutableStateOf(CityRepository.serviceEntries) }

    var showEditDialog by remember { mutableStateOf(false) }
    var editingEntry by remember { mutableStateOf<ServiceEntry?>(null) }

    // Form fields for add/edit
    var formTitle by remember { mutableStateOf("") }
    var formSubtitle by remember { mutableStateOf("") }
    var formAddress by remember { mutableStateOf("") }
    var formPhone by remember { mutableStateOf("") }
    var formTiming by remember { mutableStateOf("") }

    // Banner states
    var banner1Title by remember { mutableStateOf("ঐতিহাসিক হার্ডিঞ্জ ব্রিজ") }
    var banner1Sub by remember { mutableStateOf("ঈশ্বরদীর গৌরব ও ঐতিহ্য") }
    var banner1Img by remember { mutableStateOf("https://images.unsplash.com/photo-1590523277543-a94d2e4eb00b?auto=format&fit=crop&w=800&q=80") }

    var categoryDropdownExpanded by remember { mutableStateOf(false) }
    var showToast by remember { mutableStateOf(false) }
    var toastMessage by remember { mutableStateOf("") }

    val currentCategoryEntries = entriesMap.value.filter { it.categoryType == selectedCategory.categoryType }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AdminPanelSettings,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "অ্যাডমিন কন্ট্রোল প্যানেল",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                },
                actions = {
                    Button(
                        onClick = onLogout,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Logout, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("লগআউট", fontSize = 12.sp)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Section 1: Hero Banners
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "হিরো ব্যানার ইমেজ পরিবর্তন",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        OutlinedTextField(
                            value = banner1Title,
                            onValueChange = { banner1Title = it },
                            label = { Text("ব্যানার শিরোনাম") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = banner1Img,
                            onValueChange = { banner1Img = it },
                            label = { Text("ছবির ইমেজ URL") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true
                        )
                        Button(
                            onClick = {
                                toastMessage = "ব্যানার সফলভাবে আপডেট করা হয়েছে!"
                                showToast = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("ব্যানার সংরক্ষণ করুন")
                        }
                    }
                }
            }

            // Section 2: Category Selector & Data Management
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "ক্যাটাগরিভিত্তিক তথ্য ম্যানেজমেন্ট",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    // Category Dropdown
                    ExposedDropdownMenuBox(
                        expanded = categoryDropdownExpanded,
                        onExpandedChange = { categoryDropdownExpanded = !categoryDropdownExpanded },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = selectedCategory.title,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("ক্যাটাগরি নির্বাচন করুন") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryDropdownExpanded) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(),
                            shape = RoundedCornerShape(12.dp)
                        )
                        ExposedDropdownMenu(
                            expanded = categoryDropdownExpanded,
                            onDismissRequest = { categoryDropdownExpanded = false }
                        ) {
                            categories.forEach { cat ->
                                DropdownMenuItem(
                                    text = { Text(cat.title) },
                                    onClick = {
                                        selectedCategory = cat
                                        categoryDropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            editingEntry = null
                            formTitle = ""
                            formSubtitle = ""
                            formAddress = ""
                            formPhone = ""
                            formTiming = ""
                            showEditDialog = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("${selectedCategory.title} ক্যাটাগরিতে নতুন তথ্য যোগ করুন")
                    }
                }
            }

            // Entries for selected category
            if (currentCategoryEntries.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "এই ক্যাটাগরিতে কোনো তথ্য নেই। নতুন তথ্য যোগ করুন।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                }
            } else {
                items(currentCategoryEntries) { entry ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = entry.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = entry.subtitle,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "ঠিকানা: ${entry.address}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "মোবাইল: ${entry.phone}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Row {
                                    IconButton(
                                        onClick = {
                                            editingEntry = entry
                                            formTitle = entry.title
                                            formSubtitle = entry.subtitle
                                            formAddress = entry.address
                                            formPhone = entry.phone
                                            formTiming = entry.timing
                                            showEditDialog = true
                                        }
                                    ) {
                                        Icon(imageVector = Icons.Default.Edit, contentDescription = "এডিট", tint = MaterialTheme.colorScheme.primary)
                                    }
                                    IconButton(
                                        onClick = {
                                            val updatedList = entriesMap.value.toMutableList()
                                            updatedList.remove(entry)
                                            entriesMap.value = updatedList
                                            toastMessage = "তথ্য সফলভাবে মুছে ফেলা হয়েছে!"
                                            showToast = true
                                        }
                                    ) {
                                        Icon(imageVector = Icons.Default.Delete, contentDescription = "ডিলিট", tint = MaterialTheme.colorScheme.error)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Add / Edit Entry Dialog
    if (showEditDialog) {
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text(if (editingEntry == null) "নতুন তথ্য যোগ করুন" else "তথ্য সংশোধন করুন") },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = formTitle,
                        onValueChange = { formTitle = it },
                        label = { Text("নাম / শিরোনাম *") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = formSubtitle,
                        onValueChange = { formSubtitle = it },
                        label = { Text("উপ-শিরোনাম / পেশা *") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = formAddress,
                        onValueChange = { formAddress = it },
                        label = { Text("ঠিকানা ও এলাকা *") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = formPhone,
                        onValueChange = { formPhone = it },
                        label = { Text("মোবাইল নম্বর *") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = formTiming,
                        onValueChange = { formTiming = it },
                        label = { Text("সময়সূচি / বিবরণ") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (formTitle.isNotBlank() && formPhone.isNotBlank()) {
                            val mutableList = entriesMap.value.toMutableList()
                            if (editingEntry != null) {
                                mutableList.remove(editingEntry)
                            }
                            val newEntry = ServiceEntry(
                                id = editingEntry?.id ?: "e_${System.currentTimeMillis()}",
                                categoryType = selectedCategory.categoryType,
                                title = formTitle,
                                subtitle = formSubtitle,
                                address = formAddress,
                                phone = formPhone,
                                details = "",
                                timing = formTiming
                            )
                            mutableList.add(newEntry)
                            entriesMap.value = mutableList
                            CityRepository.serviceEntries = mutableList

                            showEditDialog = false
                            toastMessage = "তথ্য সফলভাবে সংরক্ষিত হয়েছে!"
                            showToast = true
                        }
                    }
                ) {
                    Text("সংরক্ষণ করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("বাতিল")
                }
            }
        )
    }

    if (showToast) {
        AlertDialog(
            onDismissRequest = { showToast = false },
            title = { Text("সফল!") },
            text = { Text(toastMessage) },
            confirmButton = {
                Button(onClick = { showToast = false }) {
                    Text("ঠিক আছে")
                }
            }
        )
    }
}
