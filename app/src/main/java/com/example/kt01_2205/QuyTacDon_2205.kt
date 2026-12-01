package com.example.kt01_2205

fun String.chuanHoaTen_2205(): String = this.trim()

fun String.vietTatTen_2205(): String {
    val parts = this.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
    if (parts.isEmpty()) return ""
    return parts.joinToString("") { it.first().uppercaseChar().toString() }
}
object QuyTacDon_2205 {
    fun taoMaDon_2205(soThuTu: Int): String = "D$soThuTu"

    fun phanLoai_2205(soLuong: Int): String = when (soLuong) {
        in 1..3 -> "Đơn nhỏ"
        in 4..6 -> "Đơn vừa"
        in 7..9 -> "Đơn lớn"
        else -> "Không hợp lệ"
    }
}