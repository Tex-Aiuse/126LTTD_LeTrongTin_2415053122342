package com.ute.letrongtin_2415053122342

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.R

class VatTuAdapter (
    private val danhSach: List<VatTu>,
    private val onItemClick: (VatTu) -> Unit
) : RecyclerView.Adapter<VatTuAdapter.VatTuViewHolder>() {
    public final class VatTuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtMaVatTu: TextView = itemView.findViewsById(R.id.txtMaVatTu)
        val txtTenVatTu: TextView = itemView.findViewsById(R.id.txtTenVatTu)
        val txtTonDau: TextView = itemView.findViewsById(R.id.txtTonDau)
        val txtVietTat: TextView = itemView.findViewsById(R.id.txtVietTat)
        val txtNhomPhanLoai: TextView = itemView.findViewsById(R.id.txtMaVatTu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VatTuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vat_tu, parent, false)
        return VatTuViewHolder(view)
    }

    override fun getItemCount(): Int = danhSach.size

    override fun onBindViewHolder(holder: VatTuViewHolder, position: Int) {
        val vatTu = danhSach[position]
        holder.txtMaVatTu.text = vatTu.maVatTu_2342
        holder.txtTenVatTu.text = vatTu.tenVatTu_2342
        holder.txtTonDau.text = "Tồn đầu: ${vatTu.tonDau_2342}"
        holder.txtVietTat.text = "Viết tắt: ${vatTu.tenVietTat_2342}"
        holder.txtNhomPhanLoai.text = vatTu.nhomPhanLoai_2342
        holder.itemView.setOnClickListener {  }
    }
}