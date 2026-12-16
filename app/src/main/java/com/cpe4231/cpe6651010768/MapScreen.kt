package com.cpe4231.cpe6651010768

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// ตำแหน่งหมุดคณะวิศวกรรมศาสตร์บนรูป faculty_map.png (สัดส่วนจากซ้าย/บนของรูป)
private const val PIN_X = 0.627f
private const val PIN_Y = 0.70f
private const val MAP_RATIO = 782f / 674f   // กว้าง / สูง ของรูปแผนที่

@Composable
fun MapScreen(navController: NavController) {
    val context = LocalContext.current

    // ซูม / เลื่อนแผนที่ด้วยสองนิ้ว
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    val transformState = rememberTransformableState { zoomChange, panChange, _ ->
        scale = (scale * zoomChange).coerceIn(1f, 4f)
        offset = if (scale == 1f) Offset.Zero else offset + panChange
    }

    // ลูกศรเด้งขึ้นลง
    val bounce by rememberInfiniteTransition(label = "arrow").animateFloat(
        initialValue = 0f,
        targetValue = -14f,
        animationSpec = infiniteRepeatable(tween(600), RepeatMode.Reverse),
        label = "bounce"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF0D1B3E), Color(0xFF1E3A8A))))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(12.dp)
        ) {
            Button(
                onClick = { navController.popBackStack("mainmenu", inclusive = false) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White.copy(alpha = 0.15f),
                    contentColor = Color.White
                )
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "กลับหน้าหลัก")
                Spacer(modifier = Modifier.width(6.dp))
                Text("กลับหน้าหลัก")
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text("แผนที่ตั้งคณะ", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text(
                "คณะวิศวกรรมศาสตร์ มหาวิทยาลัยรามคำแหง",
                color = Color(0xFFBBDEFB),
                fontSize = 15.sp
            )
            Spacer(modifier = Modifier.height(12.dp))

            // รูปแผนที่ + ลูกศรชี้ตำแหน่งคณะ (ซูมได้)
            Card(
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(MAP_RATIO)
                        .clipToBounds()
                        .transformable(transformState)
                ) {
                    val w = maxWidth
                    val h = maxHeight
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer(
                                scaleX = scale, scaleY = scale,
                                translationX = offset.x, translationY = offset.y
                            )
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.faculty_map),
                            contentDescription = "แผนที่มหาวิทยาลัยรามคำแหง",
                            contentScale = ContentScale.FillBounds,
                            modifier = Modifier.fillMaxSize()
                        )
                        // ป้ายข้อความ + ลูกศรชี้ลงไปที่หมุดคณะ
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .offset(x = w * PIN_X - 60.dp, y = h * PIN_Y - 108.dp + bounce.dp)
                                .width(120.dp)
                        ) {
                            Text(
                                text = "คณะวิศวะฯ อยู่ที่นี่",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                modifier = Modifier
                                    .background(Color(0xFFD32F2F), RoundedCornerShape(8.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                            Text("⬇", color = Color(0xFFD32F2F), fontSize = 40.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "ใช้สองนิ้วเพื่อซูม / เลื่อนแผนที่",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 13.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.height(16.dp))

            // เปิดใน Google Maps
            Button(
                onClick = {
                    val uri = Uri.parse("geo:0,0?q=" + Uri.encode("คณะวิศวกรรมศาสตร์ มหาวิทยาลัยรามคำแหง"))
                    try {
                        context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                    } catch (e: ActivityNotFoundException) {
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=" +
                                Uri.encode("คณะวิศวกรรมศาสตร์ มหาวิทยาลัยรามคำแหง")))
                        )
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107), contentColor = Color(0xFF0D1B3E)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.LocationOn, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("เปิดนำทางใน Google Maps", fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row {
                Text(
                    "ที่อยู่: 282 อาคารลายสือไท ถนนรามคำแหง แขวงหัวหมาก เขตบางกะปิ กรุงเทพฯ 10240",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }
    }
}
