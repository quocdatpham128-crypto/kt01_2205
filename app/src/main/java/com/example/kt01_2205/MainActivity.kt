package com.example.kt01_2205

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var edtMaQuay: EditText
    private lateinit var edtTenKhach: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var btnThem: Button
    private lateinit var txtDangChon: TextView
    private lateinit var rvDon: RecyclerView

    private val danhSachDon_2205 = mutableListOf<DonHang>()
    private var thuTuDon_2205 = 0
    private var maDangChon_2205: String? = null
    private lateinit var adapter_2205: DonHangAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtTenKhach = findViewById(R.id.edtTenKhach)
        edtSoLuong = findViewById(R.id.edtSoLuong)
        btnThem = findViewById(R.id.btnThem)
        txtDangChon = findViewById(R.id.txtDangChon)
        rvDon = findViewById(R.id.rvDon)

        adapter_2205 = DonHangAdapter(danhSachDon_2205) { donDuocBam ->
            maDangChon_2205 = donDuocBam.maDon_2205
            hienThiDangChon_2205(donDuocBam)
            moDialogChiTiet_2205(donDuocBam.maDon_2205)
        }

        rvDon.layoutManager = LinearLayoutManager(this)
        rvDon.adapter = adapter_2205
        btnThem.setOnClickListener {
            themDon_2205()
        }
    }

    fun themDon_2205() {
        edtTenKhach.error = null
        edtSoLuong.error = null
        val tenKhach_2205 = edtTenKhach.text.toString().chuanHoaTen_2205()
        val soLuongNhap = edtSoLuong.text.toString().trim()
        val soLuong_2205 = soLuongNhap.toIntOrNull()

        var coLoi = false
        if (tenKhach_2205.length !in 2..40) {
            edtTenKhach.error = "Tên khách phải từ 2 đến 40 ký tự"
            coLoi = true
        }

        if (soLuong_2205 == null || soLuong_2205 !in 1..9) {
            edtSoLuong.error = "Số ly phải là số nguyên từ 1 đến 9"
            coLoi = true
        }
        if (coLoi || soLuong_2205 == null) return

        thuTuDon_2205 += 1
        val maDon_2205 = QuyTacDon_2205.taoMaDon_2205(thuTuDon_2205)
        val vietTat = tenKhach_2205.vietTatTen_2205()
        val nhomDon = QuyTacDon_2205.phanLoai_2205(soLuong_2205)
        val donMoi = DonHang(
            maDon_2205 = maDon_2205,
            tenKhach_2205 = tenKhach_2205,
            soLuong_2205 = soLuong_2205,
            tenVietTat_2205 = vietTat,
            nhomPhanLoai_2205 = nhomDon
        )
        danhSachDon_2205.add(donMoi)
        adapter_2205.capNhatDanhSach_2205(danhSachDon_2205)

        edtTenKhach.text?.clear()
        edtSoLuong.text?.clear()
        edtTenKhach.error = null
        edtSoLuong.error = null

        maDangChon_2205?.let { ma ->
            danhSachDon_2205.find { it.maDon_2205 == ma }?.let {
                hienThiDangChon_2205(it)
            }
        }
    }

    private fun hienThiDangChon_2205(don: DonHang) {
        txtDangChon.text = "${don.maDon_2205} • ${don.tenKhach_2205} • ${don.soLuong_2205} ly • ${don.tienGoc_2205}đ"
    }
    private fun moDialogChiTiet_2205(maDon: String) {
        val don = danhSachDon_2205.find { it.maDon_2205 == maDon } ?: return
        val chiTiet = """
            Mã: ${don.maDon_2205}
            Tên đầy đủ: ${don.tenKhach_2205}
            Số lượng ban đầu: ${don.soLuong_2205}
             Tên viết tắt: ${don.tenVietTat_2205}
            Nhóm phân loại: ${don.nhomPhanLoai_2205}
            Tiền gốc: ${don.tienGoc_2205}đ
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Chi tiết đơn")
            .setMessage(chiTiet)
            .setPositiveButton("Đóng", null)
            .show()
    }
}