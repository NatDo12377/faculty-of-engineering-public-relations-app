package com.cpe4231.cpe6651010768.applyonline

// ข้อมูลผู้สมัครที่จะบันทึกลง Firebase Realtime Database (10 รายการตามข้อ 1.5)
data class UserData(
    var title: String? = null,        // 1) คำนำหน้านาม
    var firstname: String? = null,    // 2) ชื่อ
    var lastname: String? = null,     // 3) นามสกุล
    var dateOfBirth: String? = null,  // 4) วันเดือนปีเกิด (dd/MM/yyyy)
    var age: Int? = null,             // 5) อายุ
    var sex: String? = null,          // 6) เพศ
    var email: String? = null,        // 7) อีเมล
    var mobilephone: String? = null,  // 8) เบอร์โทรศัพท์เคลื่อนที่
    var address: String? = null,      // 9) ที่อยู่
    var subject: String? = null       // 10) สาขาวิชาที่สนใจ
)
