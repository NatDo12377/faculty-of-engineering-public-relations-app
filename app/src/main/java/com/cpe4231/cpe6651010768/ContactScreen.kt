// ContactScreen.kt
package com.cpe4231.cpe6651010768

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.io.IOException

// ฟอนต์ TH Sarabun New (ไฟล์ res/font/thsarabunnew.ttf)
val SarabunFont = FontFamily(Font(R.font.thsarabunnew))

private val EngBlue = Color(0xFF1E3A8A)

// ประเภทของข้อมูลแต่ละบรรทัดในไฟล์ contact.txt
private enum class ContactType { TITLE, ADDRESS, PHONE, EMAIL }

private data class ContactLine(val type: ContactType, val label: String?, val value: String)

/**
 * แปลงข้อความจาก contact.txt เป็นกลุ่มข้อมูล (แบ่งกลุ่มด้วยบรรทัดว่าง)
 * บรรทัดแรกของแต่ละกลุ่มคือชื่อหน่วยงาน บรรทัดถัดไปแยก "หัวข้อ : ข้อมูล"
 */
private fun parseContact(text: String): List<List<ContactLine>> {
    val blocks = mutableListOf<MutableList<ContactLine>>()
    var current = mutableListOf<ContactLine>()
    text.lines().map { it.trim() }.forEach { line ->
        if (line.isEmpty()) {
            if (current.isNotEmpty()) { blocks.add(current); current = mutableListOf() }
            return@forEach
        }
        val parts = line.split(":", limit = 2).map { it.trim() }
        val label = if (parts.size == 2) parts[0] else null
        val value = if (parts.size == 2) parts[1] else line
        val key = (label ?: "").lowercase()
        val type = when {
            current.isEmpty() -> ContactType.TITLE
            key.contains("โทร") || key.contains("tel") -> ContactType.PHONE
            key.contains("อีเมล") || key.contains("email") || value.contains("@") -> ContactType.EMAIL
            else -> ContactType.ADDRESS
        }
        current.add(ContactLine(type, label, value))
    }
    if (current.isNotEmpty()) blocks.add(current)
    return blocks
}

@Composable
fun ContactScreen(navController: NavController) {
    // 1. รับ Context จาก Composable
    val context = LocalContext.current

    // 2. ใช้ remember เพื่ออ่านไฟล์เพียงครั้งเดียวเมื่อ Composable ถูกเรียกใช้ครั้งแรก
    val fileContent = remember {
        // กำหนดชื่อไฟล์ .txt ของคุณ (อยู่ในโฟลเดอร์ app/src/main/assets)
        readAssetFile(context, "contact.txt")
    }
    val blocks = remember(fileContent) { parseContact(fileContent) }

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
                        listOf(Color.Black.copy(alpha = 0.5f), Color.Black.copy(alpha = 0.85f))
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // ปุ่มกลับไปหน้าหลัก
            Button(
                onClick = { navController.popBackStack("mainmenu", inclusive = false) },
                colors = ButtonDefaults.buttonColors(containerColor = EngBlue, contentColor = Color.White)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "กลับหน้าหลัก")
                Spacer(modifier = Modifier.width(8.dp))
                Text("กลับหน้าหลัก", fontFamily = SarabunFont, fontWeight = FontWeight.SemiBold, fontSize = 21.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ส่วนหัว
            Text(
                text = "ติดต่อคณะ",
                color = Color.White,
                fontFamily = SarabunFont,
                fontWeight = FontWeight.Bold,
                fontSize = 46.sp
            )
            Text(
                text = "Contact Us",
                color = Color(0xFFBBDEFB),
                fontSize = 18.sp,
                letterSpacing = 3.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 3. แสดงข้อมูลที่อ่านได้จากไฟล์ เป็นการ์ดแยกตามกลุ่ม (ภาษาไทย / English)
            blocks.forEach { block ->
                ContactCard(block, context)
                Spacer(modifier = Modifier.height(16.dp))
            }

            Text(
                text = "แตะที่เบอร์โทรเพื่อโทรออก หรือแตะอีเมลเพื่อส่งอีเมล",
                color = Color.White,
                fontFamily = SarabunFont,
                fontWeight = FontWeight.SemiBold,
                fontSize = 21.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
private fun ContactCard(lines: List<ContactLine>, context: Context) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.97f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            lines.forEach { line ->
                when (line.type) {
                    ContactType.TITLE -> Row(verticalAlignment = Alignment.CenterVertically) {
                        IconCircle(Icons.Filled.Home, EngBlue)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = line.value,
                            fontFamily = SarabunFont,
                            fontWeight = FontWeight.Bold,
                            fontSize = 27.sp,
                            lineHeight = 29.sp,
                            color = EngBlue
                        )
                    }
                    ContactType.ADDRESS -> InfoRow(Icons.Filled.LocationOn, Color(0xFFD32F2F), line)
                    ContactType.PHONE -> InfoRow(Icons.Filled.Phone, Color(0xFF1B5E20), line, linked = true) {
                        // โทรออกด้วยเบอร์แรก (ACTION_DIAL ไม่ต้องขอ permission)
                        val number = line.value.split(",").first().filter { it.isDigit() }.take(9)
                        openIntent(context, Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number")))
                    }
                    ContactType.EMAIL -> InfoRow(Icons.Filled.Email, Color(0xFFD84315), line, linked = true) {
                        openIntent(context, Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${line.value}")))
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoRow(
    icon: ImageVector,
    color: Color,
    line: ContactLine,
    linked: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = onClick != null) { onClick?.invoke() }
    ) {
        IconCircle(icon, color)
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            line.label?.let {
                Text(text = it, fontFamily = SarabunFont, fontSize = 19.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF555555))
            }
            Text(
                text = line.value,
                fontFamily = SarabunFont,
                fontSize = 23.sp,
                lineHeight = 25.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (linked) color else Color(0xFF1A1A1A),
                textDecoration = if (linked) TextDecoration.Underline else null
            )
        }
    }
}

@Composable
private fun IconCircle(icon: ImageVector, color: Color) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(40.dp)
            .background(color, CircleShape)
    ) {
        Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
    }
}

private fun openIntent(context: Context, intent: Intent) {
    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, "ไม่พบแอปที่รองรับ", Toast.LENGTH_SHORT).show()
    }
}

fun readAssetFile(context: Context, fileName: String): String {
    return try {
        // ใช้ bufferedReader().use { it.readText() } เพื่ออ่านเนื้อหาทั้งหมดอย่างมีประสิทธิภาพ
        context.assets.open(fileName).bufferedReader().use {
            it.readText()
        }
    } catch (e: IOException) {
        e.printStackTrace()
        "Error reading file: $fileName"
    }
}
