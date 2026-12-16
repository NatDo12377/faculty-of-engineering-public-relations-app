package com.cpe4231.cpe6651010768

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.cpe4231.cpe6651010768.applyonline.RealtimeDbRepository
import com.cpe4231.cpe6651010768.applyonline.UserData
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

private val sexOptions = listOf("ชาย", "หญิง", "ไม่ระบุ")
private val subjectOptions = listOf(
    "วิศวกรรมโยธา",
    "วิศวกรรมอุตสาหการ",
    "วิศวกรรมสิ่งแวดล้อมและความปลอดภัย",
    "วิศวกรรมคอมพิวเตอร์",
    "วิศวกรรมพลังงาน"
)
// วันเกิดเก็บเป็นมิลลิวินาที (UTC) ตามที่ DatePicker ส่งมา
private fun formatDate(millis: Long): String =
    SimpleDateFormat("dd/MM/yyyy", Locale.US).apply { timeZone = TimeZone.getTimeZone("UTC") }
        .format(millis)

private fun ageFrom(millis: Long): Int {
    val birth = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply { timeInMillis = millis }
    val now = Calendar.getInstance()
    var age = now.get(Calendar.YEAR) - birth.get(Calendar.YEAR)
    if (now.get(Calendar.DAY_OF_YEAR) < birth.get(Calendar.DAY_OF_YEAR)) age--
    return age.coerceAtLeast(0)
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ApplyOnlineScreen(navController: NavController) {
    var title by remember { mutableStateOf("") }
    var firstname by remember { mutableStateOf("") }
    var lastname by remember { mutableStateOf("") }
    var birthDate by remember { mutableStateOf<Long?>(null) }
    var sex by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var mobilephone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }

    var message by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }
    var isSaving by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    // อายุคำนวณอัตโนมัติจากวันเกิด
    val age: Int? = birthDate?.let { ageFrom(it) }

    val repository = remember { RealtimeDbRepository() }

    if (showDatePicker) {
        val pickerState = rememberDatePickerState(
            initialSelectedDateMillis = birthDate,
            // เปิดปฏิทินที่ประมาณ 18 ปีก่อน (วัยที่จะเข้าเรียนปริญญาตรี)
            initialDisplayedMonthMillis = birthDate ?: Calendar.getInstance().apply {
                add(Calendar.YEAR, -18)
            }.timeInMillis,
            // เลือกได้เฉพาะวันที่ผ่านมาแล้ว (ห้ามเลือกวันเกิดในอนาคต)
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long) =
                    utcTimeMillis <= System.currentTimeMillis()
                override fun isSelectableYear(year: Int) =
                    year <= Calendar.getInstance().get(Calendar.YEAR)
            }
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    pickerState.selectedDateMillis?.let { birthDate = it }
                    showDatePicker = false
                }) { Text("ตกลง") }
            },
            dismissButton = { TextButton(onClick = { showDatePicker = false }) { Text("ยกเลิก") } }
        ) {
            DatePicker(state = pickerState)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // ปุ่มกลับไปหน้าหลัก (Main Menu)
        Button(
            onClick = { navController.popBackStack("mainmenu", inclusive = false) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E3A8A), contentColor = Color.White)
        ) {
            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "กลับหน้าหลัก")
            Spacer(modifier = Modifier.width(8.dp))
            Text("กลับหน้าหลัก")
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text("สมัครเรียนออนไลน์", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(
            "คณะวิศวกรรมศาสตร์ มหาวิทยาลัยรามคำแหง",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF1E3A8A)
        )
        Spacer(modifier = Modifier.height(8.dp))

        // 1-3) คำนำหน้านาม ชื่อ นามสกุล
        OutlinedTextField(
            value = title, onValueChange = { title = it },
            label = { Text("คำนำหน้านาม (Title) เช่น นาย / นางสาว") },
            singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = firstname, onValueChange = { firstname = it },
            label = { Text("ชื่อ (Firstname)") },
            singleLine = true, modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = lastname, onValueChange = { lastname = it },
            label = { Text("นามสกุล (Lastname)") },
            singleLine = true, modifier = Modifier.fillMaxWidth()
        )

        // 4-5) วันเดือนปีเกิด (เลือกจากปฏิทิน) และอายุ (คำนวณอัตโนมัติ)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = birthDate?.let { formatDate(it) } ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("วันเดือนปีเกิด") },
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(Icons.Filled.DateRange, contentDescription = "เลือกวันเกิด")
                    }
                },
                modifier = Modifier
                    .weight(1.6f)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { showDatePicker = true }
            )
            OutlinedTextField(
                value = age?.toString() ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("อายุ (ปี)") },
                modifier = Modifier.weight(1f)
            )
        }

        // 6) เพศ
        Text("เพศ (Sex)", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 6.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            sexOptions.forEach { option ->
                FilterChip(selected = sex == option, onClick = { sex = option }, label = { Text(option) })
            }
        }

        // 7-9) อีเมล เบอร์โทร ที่อยู่
        OutlinedTextField(
            value = email, onValueChange = { email = it },
            label = { Text("อีเมล (Email)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = mobilephone, onValueChange = { mobilephone = it },
            label = { Text("เบอร์โทรศัพท์เคลื่อนที่ (Mobilephone)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = address, onValueChange = { address = it },
            label = { Text("ที่อยู่ (Address)") },
            minLines = 2, maxLines = 4,
            modifier = Modifier.fillMaxWidth()
        )

        // 10) สาขาวิชาที่สนใจ
        Text("สาขาวิชาที่สนใจเข้าศึกษา (Subject)", style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 6.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            subjectOptions.forEach { option ->
                FilterChip(selected = subject == option, onClick = { subject = option }, label = { Text(option) })
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            enabled = !isSaving,
            onClick = {
                val valid = title.isNotBlank() && firstname.isNotBlank() && lastname.isNotBlank() &&
                        birthDate != null && sex.isNotBlank() && email.contains("@") &&
                        mobilephone.count { it.isDigit() } >= 9 && address.isNotBlank() &&
                        subject.isNotBlank()

                if (!valid) {
                    isError = true
                    message = "กรุณากรอกข้อมูลให้ครบทุกช่อง (อีเมลต้องมี @ และเบอร์โทรอย่างน้อย 9 หลัก)"
                    return@Button
                }

                isSaving = true
                val newUser = UserData(
                    title = title.trim(),
                    firstname = firstname.trim(),
                    lastname = lastname.trim(),
                    dateOfBirth = birthDate?.let { formatDate(it) },
                    age = age,
                    sex = sex,
                    email = email.trim(),
                    mobilephone = mobilephone.trim(),
                    address = address.trim(),
                    subject = subject
                )
                repository.saveUserData(
                    newUser,
                    onSuccess = { key ->
                        isSaving = false
                        isError = false
                        message = "ลงทะเบียนสำเร็จ! (ID: $key)"
                        title = ""; firstname = ""; lastname = ""; birthDate = null; sex = ""
                        email = ""; mobilephone = ""; address = ""; subject = ""
                    },
                    onFailure = { e ->
                        isSaving = false
                        isError = true
                        message = "บันทึกไม่สำเร็จ: ${e.message}"
                    }
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(if (isSaving) "กำลังบันทึก..." else "ลงทะเบียน", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            message,
            color = if (isError) MaterialTheme.colorScheme.error else Color(0xFF2E7D32),
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(24.dp))
    }
}
