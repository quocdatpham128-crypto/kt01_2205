package com.example.kt01_2205

data class DonHang(
    val maDon_2205: String,
    val tenKhach_2205: String,
    val soLuong_2205: Int,
    val tenVietTat_2205: String,
    val nhomPhanLoai_2205: String
) {val tienGoc_2205: Int
    get() = soLuong_2205 * 10_000
}