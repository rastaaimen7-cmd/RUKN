
package com.rukn.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection

private val Dark = Color(0xFF101A19)
private val CardDark = Color(0xFF1B2926)
private val Gold = Color(0xFFD1B779)
private val Cream = Color(0xFFF5F3ED)
private val Muted = Color(0xFF9CA9A5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RuknApp()
        }
    }
}

@Composable
fun RuknApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Gold,
            background = Dark,
            surface = CardDark
        )
    ) {
        CompositionLocalProvider(
            LocalLayoutDirection provides LayoutDirection.Rtl
        ) {
            Scaffold(
                containerColor = Dark,
                bottomBar = {
                    NavigationBar(
                        containerColor = CardDark
                    ) {
                        val tabs = listOf(
                            "الرئيسية", "القبلة",
                            "القرآن", "الأذكار"
                        )

                        tabs.forEachIndexed { index, title ->
                            NavigationBarItem(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                icon = {
                                    Text(
                                        listOf("⌂", "◉", "۞", "♡")[index],
                                        fontSize = 22.sp
                                    )
                                },
                                label = {
                                    Text(title, fontSize = 11.sp)
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Gold,
                                    selectedTextColor = Gold,
                                    indicatorColor = Dark,
                                    unselectedIconColor = Muted,
                                    unselectedTextColor = Muted
                                )
                            )
                        }
                    }
                }
            ) { padding ->
                if (selectedTab == 0) {
                    HomeScreen(Modifier.padding(padding))
                } else {
                    Box(
                        Modifier.fillMaxSize()
                            .padding(padding)
                            .background(Dark),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            listOf("", "القبلة", "القرآن الكريم", "الأذكار")[selectedTab],
                            color = Gold,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Dark)
            .padding(20.dp)
    ) {
        Spacer(Modifier.height(20.dp))

        Text(
            "رُكْن",
            color = Gold,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "السلام عليكم ورحمة الله",
            color = Cream,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "رفيقك في طريق الصلاة",
            color = Muted,
            fontSize = 13.sp
        )

        Spacer(Modifier.height(30.dp))

        Text(
            "الصلاة القادمة",
            color = Cream,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardDark
            )
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("—", color = Gold, fontSize = 36.sp)

                Text(
                    "سيتم تحديد الصلاة القادمة",
                    color = Cream,
                    fontSize = 15.sp
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "مواقيت الصلاة حسب موقعك",
                    color = Muted,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(Modifier.height(28.dp))

        Text(
            "الصلوات اليومية",
            color = Cream,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        listOf("الفجر", "الظهر", "العصر", "المغرب", "العشاء")
            .forEach { prayer ->
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(prayer, color = Cream, fontSize = 15.sp)
                    Text("--:--", color = Gold, fontSize = 15.sp)
                }

                HorizontalDivider(
                    color = Muted.copy(alpha = 0.2f)
                )
            }

        Spacer(Modifier.height(25.dp))

        Text(
            "اكتشف رُكْن",
            color = Cream,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Feature("القرآن الكريم", Modifier.weight(1f))
            Feature("الأذكار", Modifier.weight(1f))
        }

        Spacer(Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Feature("اتجاه القبلة", Modifier.weight(1f))
            Feature("التسبيح", Modifier.weight(1f))
        }
    }
}

@Composable
fun Feature(title: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(85.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardDark
        )
    ) {
        Box(
            Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                title,
                color = Gold,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }
    }
}
