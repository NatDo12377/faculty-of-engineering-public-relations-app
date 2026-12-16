package com.cpe4231.cpe6651010768

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// ข้อมูลสาขาวิชาและสายงานที่ทำได้หลังจบการศึกษา
data class MajorCareer(
    val name: String,
    val nameEn: String,
    val icon: ImageVector,
    val color: Color,
    val careers: List<String>
)

val majorCareers = listOf(
    MajorCareer(
        name = "วิศวกรรมโยธา",
        nameEn = "Civil Engineering",
        icon = Icons.Filled.Home,
        color = Color(0xFF8D6E63),
        careers = listOf(
            "วิศวกรโครงสร้าง ออกแบบอาคาร สะพาน",
            "วิศวกรควบคุมงานก่อสร้าง (Site Engineer)",
            "วิศวกรงานทาง ถนน และระบบขนส่ง",
            "วิศวกรแหล่งน้ำ ชลประทาน และเขื่อน",
            "วิศวกรประเมินราคาและบริหารโครงการ",
            "วิศวกรในหน่วยงานราชการ เช่น กรมทางหลวง กรมโยธาธิการ"
        )
    ),
    MajorCareer(
        name = "วิศวกรรมอุตสาหการ",
        nameEn = "Industrial Engineering",
        icon = Icons.Filled.Settings,
        color = Color(0xFF546E7A),
        careers = listOf(
            "วิศวกรการผลิต (Production Engineer)",
            "วิศวกรวางแผนและควบคุมการผลิต",
            "วิศวกรควบคุมคุณภาพ (QC / QA Engineer)",
            "วิศวกรโลจิสติกส์และโซ่อุปทาน",
            "วิศวกรปรับปรุงกระบวนการ (Lean / Kaizen)",
            "ที่ปรึกษาด้านการจัดการอุตสาหกรรม"
        )
    ),
    MajorCareer(
        name = "วิศวกรรมสิ่งแวดล้อมและความปลอดภัย",
        nameEn = "Environmental and Safety Engineering",
        icon = Icons.Filled.Warning,
        color = Color(0xFF2E7D32),
        careers = listOf(
            "เจ้าหน้าที่ความปลอดภัยในการทำงาน (จป.วิชาชีพ)",
            "วิศวกรความปลอดภัยในโรงงานอุตสาหกรรม",
            "วิศวกรออกแบบระบบบำบัดน้ำเสียและอากาศเสีย",
            "นักวิเคราะห์ผลกระทบสิ่งแวดล้อม (EIA)",
            "วิศวกรจัดการของเสียและกากอุตสาหกรรม",
            "ผู้ตรวจประเมินระบบ ISO 14001 / ISO 45001"
        )
    ),
    MajorCareer(
        name = "วิศวกรรมคอมพิวเตอร์",
        nameEn = "Computer Engineering",
        icon = Icons.Filled.Build,
        color = Color(0xFF1565C0),
        careers = listOf(
            "นักพัฒนาซอฟต์แวร์ / แอปพลิเคชันมือถือ",
            "วิศวกรระบบเครือข่ายและคลาวด์",
            "วิศวกรระบบสมองกลฝังตัวและ IoT",
            "นักวิเคราะห์ข้อมูล / วิศวกร AI",
            "ผู้เชี่ยวชาญด้านความปลอดภัยไซเบอร์",
            "นักวิเคราะห์และออกแบบระบบ (System Analyst)"
        )
    ),
    MajorCareer(
        name = "วิศวกรรมพลังงาน",
        nameEn = "Energy Engineering",
        icon = Icons.Filled.Star,
        color = Color(0xFFEF6C00),
        careers = listOf(
            "วิศวกรพลังงานทดแทน (โซลาร์เซลล์ พลังงานลม ชีวมวล)",
            "ผู้รับผิดชอบด้านพลังงานในโรงงาน (ผชร.)",
            "วิศวกรตรวจสอบและอนุรักษ์พลังงาน (Energy Auditor)",
            "วิศวกรในโรงไฟฟ้าและการไฟฟ้า (กฟผ. กฟภ. กฟน.)",
            "วิศวกรระบบปรับอากาศและทำความเย็น",
            "ที่ปรึกษาด้านการบริหารจัดการพลังงาน"
        )
    )
)

// --- หน้า แนะนำวิชาชีพวิศวกรรม ---
@Composable
fun CareerScreen(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize()) {
        // ภาพพื้นหลังเดียวกับหน้าเมนู
        Image(
            painter = painterResource(id = R.drawable.bg_engineer),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.6f),
                            Color.Black.copy(alpha = 0.85f)
                        )
                    )
                )
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 15.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // ส่วนหัว + ปุ่มย้อนกลับ
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "ย้อนกลับ",
                            tint = Color.White
                        )
                    }
                    Column {
                        Text(
                            text = "แนะนำวิชาชีพวิศวกรรม",
                            color = Color.White,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Engineering Careers",
                            color = Color(0xFFBBDEFB),
                            fontSize = 16.sp,
                            letterSpacing = 2.sp
                        )
                    }
                }
                Text(
                    text = "จบจาก 5 สาขาวิชาของคณะวิศวกรรมศาสตร์ ทำงานสายไหนได้บ้าง",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 15.sp,
                    modifier = Modifier.padding(start = 12.dp, top = 4.dp, bottom = 4.dp)
                )
            }

            items(majorCareers) { major ->
                MajorCareerCard(major)
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun MajorCareerCard(major: MajorCareer) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(44.dp)
                        .background(major.color, CircleShape)
                ) {
                    Icon(
                        imageVector = major.icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = major.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E3A8A)
                    )
                    Text(
                        text = major.nameEn,
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            major.careers.forEach { career ->
                Row(
                    verticalAlignment = Alignment.Top,
                    modifier = Modifier.padding(vertical = 3.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Check,
                        contentDescription = null,
                        tint = major.color,
                        modifier = Modifier
                            .size(18.dp)
                            .padding(top = 2.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = career, fontSize = 15.sp, color = Color(0xFF333333))
                }
            }
        }
    }
}
