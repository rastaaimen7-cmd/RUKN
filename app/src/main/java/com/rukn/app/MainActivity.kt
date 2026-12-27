
package com.rukn.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF073D32)
private val GreenLight = Color(0xFF125747)
private val Gold = Color(0xFFD6B66C)
private val Cream = Color(0xFFF5F0E4)
private val Muted = Color(0xFFB5C4BA)
private val Background = Color(0xFF061F1B)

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
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var tasbih by rememberSaveable { mutableIntStateOf(0) }
    var dhikrCount by rememberSaveable { mutableIntStateOf(0) }

    val tabs = listOf("الرئيسية", "القرآن", "الأذكار", "القبلة", "التسبيح")
    val icons = listOf("⌂", "۞", "♡", "⌖", "◉")

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Gold,
            background = Background,
            surface = Green,
            onPrimary = Background,
            onBackground = Cream,
            onSurface = Cream
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(
                    containerColor = Green,
                    contentColor = Cream
                ) {
                    tabs.forEachIndexed { index, title ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Text(
                                    icons[index],
                                    fontSize = 22.sp
                                )
                            },
                            label = {
                                Text(title, fontSize = 10.sp)
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Gold,
                                selectedTextColor = Gold,
                                indicatorColor = GreenLight,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                when (selectedTab) {
                    0 -> HomeScreen { selectedTab = it }
                    1 -> QuranScreen()
                    2 -> AdhkarScreen(dhikrCount) {
                        dhikrCount++
                    }
                    3 -> QiblaScreen()
                    4 -> TasbihScreen(
                        tasbih,
                        { tasbih++ },
                        { tasbih = 0 }
                    )
                }
            }
        }
    }
}

@Composable
fun PageTitle(title: String, subtitle: String = "") {
    Column {
        Text(
            title,
            color = Cream,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )
        if (subtitle.isNotEmpty()) {
            Spacer(Modifier.height(5.dp))
            Text(subtitle, color = Muted, fontSize = 13.sp)
        }
    }
}

@Composable
fun PremiumCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Green
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            Modifier.padding(20.dp),
            content = content
        )
    }
}

@Composable
fun HomeScreen(onNavigate: (Int) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "R U K N",
                        color = Gold,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text("ركن | رفيق رحلتك الإيمانية", color = Muted, fontSize = 12.sp)
                }
                Text("۞", color = Gold, fontSize = 35.sp)
            }
        }

        item {
            Spacer(Modifier.height(5.dp))
            Text(
                "السلام عليكم ورحمة الله",
                color = Cream,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text("اجعل يومك عامراً بذكر الله", color = Muted, fontSize = 14.sp)
        }

        item {
            PremiumCard {
                Text("الصلاة القادمة", color = Gold, fontSize = 14.sp)
                Spacer(Modifier.height(12.dp))
                Text(
                    "لم يتم تحديد الموقع بعد",
                    color = Cream,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "سيتم تفعيل مواقيت الصلاة حسب موقعك في المرحلة القادمة",
                    color = Muted,
                    fontSize = 12.sp
                )
            }
        }

        item {
            Text(
                "الصلوات اليومية",
                color = Cream,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )
        }

        items(listOf("الفجر", "الظهر", "العصر", "المغرب", "العشاء")) { prayer ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .background(Green, RoundedCornerShape(15.dp))
                    .padding(17.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(prayer, color = Cream, fontSize = 15.sp)
                Text("--:--", color = Gold, fontSize = 15.sp)
            }
        }

        item {
            Text(
                "اكتشف ركن",
                color = Cream,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            FeatureRow("القرآن الكريم", "تدبر وتلاوة", "۞") {
                onNavigate(1)
            }
            Spacer(Modifier.height(10.dp))
            FeatureRow("الأذكار", "حصّن يومك بالذكر", "♡") {
                onNavigate(2)
            }
            Spacer(Modifier.height(10.dp))
            FeatureRow("اتجاه القبلة", "اعرف اتجاه مكة", "⌖") {
                onNavigate(3)
            }
            Spacer(Modifier.height(10.dp))
            FeatureRow("التسبيح", "اذكر الله أينما كنت", "◉") {
                onNavigate(4)
            }
        }
    }
}

@Composable
fun FeatureRow(
    title: String,
    description: String,
    icon: String,
    onClick: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .background(Green, RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .padding(17.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(icon, color = Gold, fontSize = 27.sp)
        Spacer(Modifier.width(15.dp))
        Column {
            Text(title, color = Cream, fontWeight = FontWeight.Bold)
            Text(description, color = Muted, fontSize = 12.sp)
        }
        Spacer(Modifier.weight(1f))
        Text("‹", color = Gold, fontSize = 25.sp)
    }
}

@Composable
fun QuranScreen() {
    val surahs = listOf(
        "الفاتحة", "البقرة", "آل عمران", "النساء",
        "المائدة", "الأنعام", "الأعراف", "الأنفال",
        "التوبة", "يونس", "هود", "يوسف",
        "الرعد", "إبراهيم", "الحجر", "النحل",
        "الإسراء", "الكهف", "مريم", "طه",
        "الأنبياء", "الحج", "المؤمنون", "النور",
        "الفرقان", "الشعراء", "النمل", "القصص",
        "العنكبوت", "الروم", "لقمان", "السجدة",
        "الأحزاب", "سبأ", "فاطر", "يس",
        "الصافات", "ص", "الزمر", "غافر",
        "فصلت", "الشورى", "الزخرف", "الدخان",
        "الجاثية", "الأحقاف", "محمد", "الفتح",
        "الحجرات", "ق", "الذاريات", "الطور",
        "النجم", "القمر", "الرحمن", "الواقعة",
        "الحديد", "المجادلة", "الحشر", "الممتحنة",
        "الصف", "الجمعة", "المنافقون", "التغابن",
        "الطلاق", "التحريم", "الملك", "القلم",
        "الحاقة", "المعارج", "نوح", "الجن",
        "المزمل", "المدثر", "القيامة", "الإنسان",
        "المرسلات", "النبأ", "النازعات", "عبس",
        "التكوير", "الانفطار", "المطففين", "الانشقاق",
        "البروج", "الطارق", "الأعلى", "الغاشية",
        "الفجر", "البلد", "الشمس", "الليل",
        "الضحى", "الشرح", "التين", "العلق",
        "القدر", "البينة", "الزلزلة", "العاديات",
        "القارعة", "التكاثر", "العصر", "الهمزة",
        "الفيل", "قريش", "الماعون", "الكوثر",
        "الكافرون", "النصر", "المسد", "الإخلاص",
        "الفلق", "الناس"
    )

    var selected by remember { mutableStateOf<String?>(null) }

    Column(Modifier.fillMaxSize().padding(22.dp)) {
        PageTitle("القرآن الكريم", "كلام الله نور القلوب")
        Spacer(Modifier.height(18.dp))

        if (selected != null) {
            PremiumCard {
                Text(selected!!, color = Gold, fontSize = 25.sp)
                Spacer(Modifier.height(12.dp))
                Text(
                    "سيتم ربط نص القرآن الكريم والتلاوة في المرحلة القادمة.",
                    color = Cream,
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    "العودة إلى السور",
                    color = Gold,
                    modifier = Modifier.clickable { selected = null }
                )
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(surahs) { surah ->
                    FeatureRow(surah, "سورة من القرآن الكريم", "۞") {
                        selected = surah
                    }
                }
            }
        }
    }
}

@Composable
fun AdhkarScreen(count: Int, onCount: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PageTitle("الأذكار", "اذكر الله تطمئن القلوب")
        Spacer(Modifier.height(28.dp))

        PremiumCard {
            Text("ذكر الله", color = Gold, fontSize = 18.sp)
            Spacer(Modifier.height(15.dp))
            Text(
                "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ",
                color = Cream,
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(15.dp))
            Text(
                "عدد النقرات: $count",
                color = Muted,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }

        Spacer(Modifier.height(25.dp))
        Button(
            onClick = onCount,
            colors = ButtonDefaults.buttonColors(containerColor = Gold),
            modifier = Modifier.fillMaxWidth().height(55.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("تسجيل الذكر", color = Background, fontSize = 17.sp)
        }

        Spacer(Modifier.height(12.dp))
        Text("اضغط بعد كل مرة تذكر فيها الله", color = Muted)
    }
}

@Composable
fun QiblaScreen() {
    Column(
        Modifier.fillMaxSize().padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PageTitle("اتجاه القبلة", "اتجه بقلبك نحو بيت الله الحرام")
        Spacer(Modifier.height(40.dp))
        PremiumCard {
            Text(
                "۞",
                color = Gold,
                fontSize = 95.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Text(
                "مكة المكرمة",
                color = Cream,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(12.dp))
            Text(
                "البوصلة الحقيقية تحتاج إلى تفعيل مستشعرات الهاتف وتحديد الموقع.",
                color = Muted,
                textAlign = TextAlign.Center,
                fontSize = 13.sp
            )
        }
    }
}

@Composable
fun TasbihScreen(
    count: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PageTitle("التسبيح", "اجعل لسانك رطباً بذكر الله")
        Spacer(Modifier.height(30.dp))

        PremiumCard {
            Text(
                "سُبْحَانَ اللَّهِ",
                color = Gold,
                fontSize = 24.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(25.dp))
            Text(
                count.toString(),
                color = Cream,
                fontSize = 65.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(20.dp))
            Button(
                onClick = onIncrement,
                modifier = Modifier.fillMaxWidth().height(65.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Gold
                )
            ) {
                Text("تسبيحة جديدة", color = Background, fontSize = 19.sp)
            }
            Spacer(Modifier.height(12.dp))
            TextButton(
                onClick = onReset,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("إعادة العداد", color = Muted)
            }
        }
    }
}
