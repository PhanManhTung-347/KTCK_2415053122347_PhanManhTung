package com.example.a126lttd02_act88_2415053122347

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VatTuAdapter(
    private val danhSach: List<VatTu>,
    private val khiChon: (String) -> Unit
) : RecyclerView.Adapter<VatTuAdapter.Holder>() {
    class Holder(val txtVatTu: TextView) : RecyclerView.ViewHolder(txtVatTu)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val textView = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_1, parent, false) as TextView
        return Holder(textView)
    }
    override fun onBindViewHolder(holder: Holder, position: Int) {
        val vatTu = danhSach[position]
        val ma = vatTu.maVatTu_2347
        holder.txtVatTu.text =
            "$ma - ${vatTu.tenVatTu_2347}\n" +
                    "Tồn đầu: ${vatTu.tonDau_2347} - " +
                    "${vatTu.tenVietTat_2347} - ${vatTu.nhomTonDau_2347}"
        holder.itemView.setOnClickListener { khiChon(ma)
        }
    }
    override fun getItemCount(): Int = danhSach.size
}
