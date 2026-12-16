package com.cpe4231.cpe6651010768

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

// โปสเตอร์สาขาวิชาทั้ง 5 สาขา (ไฟล์ใน res/drawable)
data class MajorPoster(val shortName: String, val imageRes: Int)

val majorPosters = listOf(
    MajorPoster("โยธา", R.drawable.major_civil),
    MajorPoster("อุตสาหการ", R.drawable.major_industrial),
    MajorPoster("สิ่งแวดล้อม", R.drawable.major_environmental),
    MajorPoster("คอมพิวเตอร์", R.drawable.major_computer),
    MajorPoster("พลังงาน", R.drawable.major_energy)
)

@Composable
fun CurriculumScreen(navController: NavController) {
    val pagerState = rememberPagerState(pageCount = { majorPosters.size })
    val scope = rememberCoroutineScope()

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
        ) {
            // แถบบน: ปุ่มกลับ + หัวข้อ
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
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
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("สาขาวิชาที่เปิดสอน", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("5 สาขาวิชา ปริญญาตรี (วศ.บ.)", color = Color(0xFFBBDEFB), fontSize = 13.sp)
                }
            }

            // ปุ่มเลือกสาขา (กดเพื่อกระโดดไปยังโปสเตอร์ของสาขานั้น)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                majorPosters.forEachIndexed { index, major ->
                    FilterChip(
                        selected = pagerState.currentPage == index,
                        onClick = { scope.launch { pagerState.animateScrollToPage(index) } },
                        label = { Text(major.shortName, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = Color.White.copy(alpha = 0.1f),
                            labelColor = Color.White,
                            selectedContainerColor = Color(0xFFFFC107),
                            selectedLabelColor = Color(0xFF0D1B3E)
                        )
                    )
                }
            }

            // โปสเตอร์ ปัดซ้าย/ขวาได้
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) { page ->
                Image(
                    painter = painterResource(id = majorPosters[page].imageRes),
                    contentDescription = "สาขาวิชา${majorPosters[page].shortName}",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp)
                )
            }

            // จุดบอกตำแหน่งหน้า
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
            ) {
                repeat(majorPosters.size) { i ->
                    val selected = pagerState.currentPage == i
                    Box(
                        modifier = Modifier
                            .padding(4.dp)
                            .size(if (selected) 12.dp else 8.dp)
                            .background(
                                if (selected) Color(0xFFFFC107) else Color.White.copy(alpha = 0.4f),
                                CircleShape
                            )
                    )
                }
            }
            Text(
                text = "← ปัดซ้าย / ขวา เพื่อดูสาขาอื่น →",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 13.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 6.dp)
            )
        }
    }
}
