package com.cpe4231.cpe6651010768

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.cpe4231.cpe6651010768.R // แทนที่ด้วย package name ของคุณ

// 1. กำหนดลิสต์ของรูปภาพ (คุณต้องมี Resource ID เหล่านี้ในโฟลเดอร์ res/drawable)
val imageList = listOf(
    R.drawable.poster_ad69, // รูปภาพ poster ชื่อ poster_ad69
    R.drawable.poster_ad69_2, // รูปภาพ poster ชื่อ poster_ad69_2
)

@Composable
fun AdmissionScreen(navController: NavController) {
    // State สำหรับเก็บ Index ของรูปภาพปัจจุบัน
    var currentImageIndex by remember { mutableStateOf(0) }

    // ดึง Resource ID ของรูปภาพปัจจุบัน
    val currentImageId = imageList[currentImageIndex]

    // เมื่อคลิก ให้เปลี่ยนไปที่รูปภาพถัดไป (วนกลับไปที่ 0 เมื่อถึงรูปสุดท้าย)
    val onImageClick = {
        currentImageIndex = (currentImageIndex + 1) % imageList.size
    }

    Box(
        modifier = Modifier.fillMaxSize().clickable { onImageClick() }, // คลิกที่ Box เพื่อเปลี่ยนรูปภาพ
        contentAlignment = Alignment.Center
    ) {
        // 2. ใช้ Crossfade Composable
        Crossfade(
            targetState = currentImageId, // State ที่ต้องการให้ Crossfade แอนิเมชันตาม
            animationSpec = tween(durationMillis = 1000), // แอนิเมชันใช้เวลา 1 วินาที
            label = "ImageCrossfade"
        ) { imageId ->
            // 3. เนื้อหา Composable ที่ถูกแอนิเมชัน
            // 'imageId' ในที่นี้คือค่า targetState (Resource ID) ที่ Crossfade ส่งมาให้
            Image(
                painter = painterResource(id = imageId),
                contentDescription = "Image $imageId",
                modifier = Modifier
                    .size(600.dp)
                    .padding(16.dp),
                // contentScale = ContentScale.Crop // อาจเพิ่มเพื่อจัดการการปรับขนาด
            )
        }

        // ปุ่มกลับไปหน้าหลัก (Main Menu)
        Button(
            onClick = { navController.popBackStack("mainmenu", inclusive = false) },
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1E3A8A), // สีน้ำเงินเข้ม (Engineering Blue)
                contentColor = Color.White
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "กลับหน้าหลัก"
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "กลับหน้าหลัก")
        }

        // แสดงข้อความบอกวิธีใช้งาน
        Text(
            text = "คลิกที่รูปภาพ เพื่อเปลี่ยนรูป",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(48.dp),
            style = MaterialTheme.typography.titleMedium
        )
    }
}

