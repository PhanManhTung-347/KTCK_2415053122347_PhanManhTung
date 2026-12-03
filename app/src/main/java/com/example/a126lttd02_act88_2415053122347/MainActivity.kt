package com.example.a126lttd02_act88_2415053122347

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a126lttd02_act88_2415053122347.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var  binding_2347 : ActivityMainBinding
    private lateinit var  vatTuAdapter: VatTuAdapter
    private val danhSachVatTu_2347 = mutableListOf<VatTu>()
    private var maDangChon_2347: String? = null
    private var soThuTu_2347 = 1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding_2347 = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding_2347.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        vatTuAdapter = VatTuAdapter(danhSachVatTu_2347, :: chonVatTu_2347)
        binding_2347.rvVatTu.layoutManager = LinearLayoutManager(this)
        binding_2347.rvVatTu.adapter = vatTuAdapter
        binding_2347.btnThem.setOnClickListener {
            themVatTu_2347()
        }
        binding_2347.btnXuLy.setOnClickListener {
            xuLyKho_2347()
        }
    }
    private fun chonVatTu_2347(ma:String){
        val vatTu = danhSachVatTu_2347.firstOrNull{it.maVatTu_2347 == ma}?: return
        maDangChon_2347 = ma
        binding_2347.txtDangChon.text = "Dang chon: $ma - ${vatTu.tenVatTu_2347} - Ton dau: ${vatTu.tonDau_2347}"
        AlertDialog.Builder(this)
            .setTitle("Chi tiet vat tu")
            .setMessage(
                "Ma: $ma\n" +
                        "Ten: ${vatTu.tenVatTu_2347}\n"+
                        "Ton dau: ${vatTu.tenVietTat_2347}\n" +
                        "Ten viet tat: ${vatTu.tenVietTat_2347}\n"+
                        "Nhom: ${vatTu.nhomTonDau_2347}"
            ).setPositiveButton("Dong", null).show()
    }
    private fun themVatTu_2347(){
        val ten = binding_2347.edtTenVatTu.text.toString().chuanHoaTen_2347()
        val tonDau = binding_2347.edtTonDau.text.toString().trim().toIntOrNull()
        val tenHopLe = ten.length in 2..40
        val tonHopLe = tonDau in 1..9 && tonDau != null
        binding_2347.edtTenVatTu.error = if (tenHopLe) null else "Ten phai dai tu 2 den 40 ky tu"
        binding_2347.edtTonDau.error = if (tonHopLe) null else "So luong ton phai tu 1 den 9"
        if (!tenHopLe || !tonHopLe){
            Toast.makeText(this, "Vui long kiem tra lai!", Toast.LENGTH_SHORT).show()
            return
        }
        val vatTu = VatTu(maVatTu_2347 = QuyTacVatTu_2347.taoMaVatTu_2347(soThuTu_2347),
            tenVatTu_2347 = ten,
            tonDau_2347 = tonDau,
            tenVietTat_2347 = ten.vietTatTen_2347()
        , nhomTonDau_2347 = QuyTacVatTu_2347.phanLoai_2347(tonDau))
        danhSachVatTu_2347.add(vatTu)
        soThuTu_2347++
        vatTuAdapter.notifyItemInserted(danhSachVatTu_2347.lastIndex)
        binding_2347.edtTenVatTu.text.clear()
        binding_2347.edtTonDau.text.clear()
    }
    fun xuLyKho_2347(){
        val soXuLy = binding_2347.edtSoXuLy.text.trim().toString().toIntOrNull()?: -1
        val ghiChu = binding_2347.edtGhiChu.text.trim().toString()
        val ghiChuHopLe = ghiChu.length in 3..40
        binding_2347.edtSoXuLy.error = if (soXuLy >0) null else "So xu ly khong hop le"
        binding_2347.edtGhiChu.error = if (ghiChuHopLe) null else "Ghi chu khong hop le"
        if (soXuLy < 0 || !ghiChuHopLe){
            Toast.makeText(this, "Vui long kiem tra lai du lieu hop le", Toast.LENGTH_SHORT).show()
            return
        }
    }
}