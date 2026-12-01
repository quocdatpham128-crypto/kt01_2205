package com.example.kt01_2205

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DonHangAdapter(private var danhSach: List<DonHang>,
                     private val onClickDon_2205: (DonHang) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val txtItemDon: TextView = itemView.findViewById(R.id.txtItemDon)

        fun bind(don: DonHang) {
            txtItemDon.text =
                "${don.maDon_2205} • ${don.tenKhach_2205} • ${don.soLuong_2205} ly • ${don.tienGoc_2205}đ"
            itemView.setOnClickListener {
                onClickDon_2205(don)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_don_hang, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(danhSach[position])
    }

    override fun getItemCount(): Int = danhSach.size
    fun capNhatDanhSach_2205(dsMoi: List<DonHang>) {
        danhSach = dsMoi.toList()
        notifyDataSetChanged()
    }
}