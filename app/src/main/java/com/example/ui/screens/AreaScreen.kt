package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AreaScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationCity,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "উপজেলা ও এলাকা পরিচিতি",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            InfoCard(
                title = "ঈশ্বরদী উপজেলা পরিচিতি",
                description = "ঈশ্বরদী বাংলাদেশের পাবনা জেলার অন্তর্গত একটি গুরুত্বপূর্ণ উপজেলা ও বাণিজ্যকেন্দ্র। এটি দেশের বৃহত্তম রেলওয়ে জংশন এবং ঐতিহাসিক হার্ডিঞ্জ ব্রিজের জন্য বিশ্বজুড়ে পরিচিত। রূপপুর পারমাণবিক বিদ্যুৎ কেন্দ্র এই উপজেলায় অবস্থিত হওয়ায় এর অর্থনৈতিক ও কৌশলগত গুরুত্ব অপরিসীম।",
                icon = Icons.Default.Info
            )

            InfoCard(
                title = "প্রশাসনিক এলাকা",
                description = "ঈশ্বরদী উপজেলা ১টি পৌরসভা (ঈশ্বরদী পৌরসভা) এবং ৭টি ইউনিয়নের (পাকশী, সাহাপুর, সলিমপুর, লক্ষ্মীকুণ্ডা, দাশুড়িয়া, মুলাডুলি, ও সাঁড়া) সমন্বয়ে গঠিত। এখানে রয়েছে বিখ্যাত ইক্ষু গবেষণা ইনস্টিটিউট এবং দেশের অন্যতম বড় শ্যুট মিল।",
                icon = Icons.Default.AccountBalance
            )

            InfoCard(
                title = "যোগাযোগ ব্যবস্থা",
                description = "ঈশ্বরদী রেলওয়ে জংশন দেশের উত্তর ও দক্ষিণবঙ্গের সাথে ঢাকাকে সংযুক্ত করেছে। এছাড়া সড়কপথে ঢাকা, রাজশাহী, পাবনা ও কুষ্টিয়ার সাথে চমৎকার যোগাযোগ রয়েছে। পাকশীতে লালন শাহ সেতু যোগাযোগের ক্ষেত্রে বিপ্লব এনেছে।",
                icon = Icons.Default.Train
            )

            InfoCard(
                title = "শিক্ষা ও সংস্কৃতি",
                description = "এই অঞ্চলে ঈশ্বরদী সরকারি কলেজ, সরকারি এস.এম. মডেল হাই স্কুলসহ অনেক নামকরা শিক্ষাপ্রতিষ্ঠান রয়েছে। সংস্কৃতি ও খেলাধুলায় ঈশ্বরদীর গৌরবোজ্জ্বল ঐতিহ্য দীর্ঘদিনের।",
                icon = Icons.Default.School
            )
        }
    }
}

@Composable
fun InfoCard(
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(40.dp),
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 22.sp
            )
        }
    }
}
