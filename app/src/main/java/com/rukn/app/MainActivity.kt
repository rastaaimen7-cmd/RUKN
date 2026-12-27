package com.rukn.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

private val Green = Color(0xFF064E3B)
private val DarkGreen = Color(0xFF00382D)
private val Gold = Color(0xFFD6B66F)
private val Cream = Color(0xFFF8F6F0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(0, 56, 45)
        window.navigationBarColor = android.graphics.Color.rgb(0, 56, 45)

        setContent {
            MaterialTheme {
                RuknApp()
            }
        }
    }
}

@Composable
fun RuknApp() {
    var page by remember { mutableStateOf("الرئيسية") }
    var count by remember { mutableIntStateOf(0) }
    var target by remember { mutableIntStateOf(33) }
    var selectedDhikr by remember { mutableStateOf("سبحان الله") }
    var selectedSurah by remember { mutableStateOf("") }

    BackHandler(page != "الرئيسية") {
        page = "الرئيسية"
    }

    val features = listOf(
        "📖" to "القرآن الكريم",
        "📿" to "المسبحة",
        "🕌" to "مواقيت الصلاة",
        "🤲" to "الأذكار والأدعية",
        "🧭" to "القبلة",
        "⚙️" to "الإعدادات"
    )

    Column(
        Modifier
            .fillMaxSize()
            .background(Cream)
    ) {
        Box(Modifier.weight(1f)) {
            when (page) {
                "الرئيسية" -> HomeScreen(features) { page = it }
                "القرآن الكريم" -> QuranScreen(
                    selectedSurah,
                    { selectedSurah = it },
                    { page = "قراءة القرآن" }
                )
                "قراءة القرآن" -> QuranReader(selectedSurah)
                "المسبحة" -> TasbihScreen(
                    count, target, selectedDhikr,
                    { count = it },
                    { target = it },
                    { selectedDhikr = it }
                )
                "مواقيت الصلاة" -> PrayerScreen()
                "الأذكار والأدعية" -> AdhkarScreen()
                "القبلة" -> SimpleScreen(
                    "🧭", "اتجاه القبلة",
                    "سيتم ربط البوصلة بمستشعرات الهاتف في المرحلة التالية."
                )
                else -> SimpleScreen(
                    "⚙️", "الإعدادات",
                    "إعدادات RUKN"
                )
            }
        }

        NavigationBar(
            containerColor = DarkGreen,
            contentColor = Color.White
        ) {
            listOf(
                "الرئيسية" to "⌂",
                "القرآن الكريم" to "📖",
                "المسبحة" to "📿",
                "مواقيت الصلاة" to "🕌"
            ).forEach { item ->
                NavigationBarItem(
                    selected = page == item.first,
                    onClick = { page = item.first },
                    icon = {
                        Text(item.second, fontSize = 21.sp)
                    },
                    label = {
                        Text(item.first, fontSize = 10.sp)
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Gold,
                        selectedTextColor = Gold,
                        indicatorColor = Color(0xFF155D49),
                        unselectedIconColor = Color.White,
                        unselectedTextColor = Color.White
                    )
                )
            }
        }
    }
}

@Composable
fun Header(title: String, subtitle: String = "") {
    Column(
        Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(DarkGreen, Green)
                )
            )
            .padding(22.dp)
    ) {
        Text(
            "☪ RUKN",
            color = Gold,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(15.dp))
        Text(
            title,
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        if (subtitle.isNotEmpty()) {
            Text(subtitle, color = Color.White.copy(alpha = .8f))
        }
    }
}

@Composable
fun HomeScreen(
    features: List<Pair<String, String>>,
    navigate: (String) -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(230.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(DarkGreen, Green)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("☪", fontSize = 45.sp, color = Gold)
                Text(
                    "RUKN",
                    fontSize = 43.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 4.sp
                )
                Text(
                    "رُكن",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "حياتك أقرب إلى الطمأنينة",
                    color = Gold,
                    fontSize = 13.sp
                )
            }
        }

        Column(Modifier.padding(16.dp)) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(25.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text(
                        "📍 الجزائر",
                        color = Green,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "الصلاة القادمة",
                        color = Green,
                        fontSize = 17.sp
                    )
                    Text(
                        "مواقيت الصلاة",
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "اعرض المواقيت حسب موقعك",
                        color = Color.Gray
                    )
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = {
                            navigate("مواقيت الصلاة")
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Green
                        )
                    ) {
                        Text("عرض مواقيت الصلاة")
                    }
                }
            }

            Spacer(Modifier.height(25.dp))

            Text(
                "اكتشف خدمات رُكن",
                fontSize = 21.sp,
                color = Green,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(15.dp))

            features.chunked(2).forEach { row ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    row.forEach { feature ->
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .padding(bottom = 12.dp)
                                .height(125.dp)
                                .clickable {
                                    navigate(feature.second)
                                },
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(3.dp)
                        ) {
                            Column(
                                Modifier
                                    .fillMaxSize()
                                    .padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(feature.first, fontSize = 35.sp)
                                Spacer(Modifier.height(7.dp))
                                Text(
                                    feature.second,
                                    fontWeight = FontWeight.Bold,
                                    color = Green,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                    if (row.size == 1) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }

            Text(
                "﴿ فَاذْكُرُونِي أَذْكُرْكُمْ ﴾",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp),
                fontSize = 23.sp,
                color = Green,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TasbihScreen(
    count: Int,
    target: Int,
    dhikr: String,
    onCount: (Int) -> Unit,
    onTarget: (Int) -> Unit,
    onDhikr: (String) -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Header("المسبحة الإلكترونية", "اذكر الله واطمئن قلبك")

        Column(
            Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            var showOptions by remember { mutableStateOf(false) }

            OutlinedButton(onClick = {
                showOptions = true
            }) {
                Text(dhikr, color = Green)
            }

            DropdownMenu(
                expanded = showOptions,
                onDismissRequest = { showOptions = false }
            ) {
                listOf(
                    "سبحان الله",
                    "الحمد لله",
                    "الله أكبر",
                    "أستغفر الله",
                    "لا إله إلا الله",
                    "اللهم صل وسلم على نبينا محمد"
                ).forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            onDhikr(it)
                            onCount(0)
                            showOptions = false
                        }
                    )
                }
            }

            Spacer(Modifier.height(25.dp))

            Text(
                "المسبحة",
                color = Green,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )

            Spacer(Modifier.height(20.dp))

            // شكل خرز دائري تفاعلي

            Box(
                Modifier.size(280.dp),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.foundation.Canvas(
                    Modifier.fillMaxSize()
                ) {
                    drawCircle(
                        color = Gold,
                        style = androidx.compose.ui.graphics.drawscope.Stroke(
                            width = 9f
                        )
                    )
                    for (i in 0 until 33) {
                        val angle = Math.toRadians(
                            (i * 360.0 / 33.0) - 90
                        )
                        val radius = size.minDimension * .43f
                        val x = center.x + radius *
                            kotlin.math.cos(angle).toFloat()
                        val y = center.y + radius *
                            kotlin.math.sin(angle).toFloat()

                        drawCircle(
                            color = if (i < count % 33)
                                Gold else Green,
                            radius = 9f,
                            center = androidx.compose.ui.geometry.Offset(x, y)
                        )
                    }
                }

                Box(
                    Modifier
                        .size(145.dp)
                        .clip(CircleShape)
                        .background(Green)
                        .clickable {
                            onCount(count + 1)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            count.toString(),
                            fontSize = 43.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            "اضغط للتسبيح",
                            fontSize = 12.sp,
                            color = Gold
                        )
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                "$count / $target",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = Green
            )

            LinearProgressIndicator(
                progress = {
                    (count.toFloat() / target).coerceIn(0f, 1f)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 15.dp)
                    .height(8.dp)
                    .clip(CircleShape),
                color = Gold,
                trackColor = Color.LightGray
            )

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(33, 99, 100).forEach {
                    OutlinedButton(
                        onClick = { onTarget(it) }
                    ) {
                        Text("$it")
                    }
                }
            }

            Spacer(Modifier.height(15.dp))

            Button(
                onClick = { onCount(0) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Green
                )
            ) {
                Text("إعادة ضبط العداد")
            }
        }
    }
}

@Composable
fun QuranScreen(
    selected: String,
    onSelect: (String) -> Unit,
    openReader: () -> Unit
) {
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

    Column {
        Header("القرآن الكريم", "نور قلبك بآيات الله")

        Text(
            "114 سورة • 30 جزءاً",
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            color = Green,
            fontWeight = FontWeight.Bold
        )

        LazyColumn {
            items(surahs) { surah ->
                ListItem(
                    headlineContent = {
                        Text(surah, fontWeight = FontWeight.Bold)
                    },
                    leadingContent = {
                        Text("۞", color = Gold, fontSize = 24.sp)
                    },
                    supportingContent = {
                        Text("اضغط لفتح السورة")
                    },
                    modifier = Modifier.clickable {
                        onSelect(surah)
                        openReader()
                    }
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun QuranReader(surah: String) {
    Column(Modifier.fillMaxSize()) {
        Header(surah, "القرآن الكريم")

        Box(
            Modifier
                .fillMaxSize()
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                fontSize = 25.sp,
                color = Green,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun PrayerScreen() {
    val prayers = listOf(
        "الفجر" to "05:30",
        "الشروق" to "07:05",
        "الظهر" to "12:45",
        "العصر" to "15:30",
        "المغرب" to "17:55",
        "العشاء" to "19:15"
    )

    Column(Modifier.fillMaxSize()) {
        Header("مواقيت الصلاة", "الجزائر")

        Text(
            "المنطقة الزمنية: " +
                java.util.TimeZone.getDefault().id,
            modifier = Modifier.padding(20.dp),
            color = Green,
            fontWeight = FontWeight.Bold
        )

        Text(
            SimpleDateFormat(
                "HH:mm:ss",
                Locale.getDefault()
            ).format(Date()),
            modifier = Modifier.fillMaxWidth(),
            fontSize = 35.sp,
            color = Green,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(15.dp))

        prayers.forEach { prayer ->
            ListItem(
                headlineContent = {
                    Text(
                        prayer.first,
                        fontWeight = FontWeight.Bold
                    )
                },
                trailingContent = {
                    Text(
                        prayer.second,
                        color = Green,
                        fontSize = 19.s
