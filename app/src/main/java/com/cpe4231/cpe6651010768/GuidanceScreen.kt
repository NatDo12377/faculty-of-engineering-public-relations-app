package com.cpe4231.cpe6651010768

import androidx.annotation.OptIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import androidx.navigation.NavController

private val highlights = listOf(
    "🎓 5 สาขาวิชา: โยธา อุตสาหการ สิ่งแวดล้อม คอมพิวเตอร์ พลังงาน",
    "🕒 เรียนได้ทั้งในเวลาราชการ และนอกเวลา (เย็น / เสาร์-อาทิตย์)",
    "📚 มีโครงการ Pre Degree เก็บหน่วยกิตล่วงหน้าได้",
    "🌐 สมัครออนไลน์ได้ที่ www.eng.ru.ac.th"
)

@OptIn(UnstableApi::class)
@Composable
fun GuidanceScreen(navController: NavController) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    // สร้าง ExoPlayer สำหรับวิดีโอแนะนำการเรียน (ไฟล์ res/raw/guidance_video.mp4)
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(
                MediaItem.fromUri("android.resource://${context.packageName}/${R.raw.guidance_video}")
            )
            prepare()
            playWhenReady = true
        }
    }

    // หยุดเมื่อแอปถูกย่อ / เล่นต่อเมื่อกลับมา / คืนทรัพยากรเมื่อออกจากหน้านี้
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> exoPlayer.pause()
                Lifecycle.Event.ON_RESUME -> exoPlayer.play()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            exoPlayer.release()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF0D1B3E), Color(0xFF1E3A8A))))
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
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
        Text("แนะนำการเรียน", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text("เรียนวิศวะ ที่รามคำแหง", color = Color(0xFFFFC107), fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(12.dp))

        // วิดีโอ (PlayerView พร้อมปุ่มควบคุม)
        AndroidView(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.Black),
            factory = {
                PlayerView(it).apply {
                    player = exoPlayer
                    useController = true
                    setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_FIT)
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("ทำไมต้องเรียนวิศวะ รามคำแหง?", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E3A8A))
                highlights.forEach { line ->
                    Row { Text(line, fontSize = 15.sp, color = Color(0xFF222222)) }
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}
