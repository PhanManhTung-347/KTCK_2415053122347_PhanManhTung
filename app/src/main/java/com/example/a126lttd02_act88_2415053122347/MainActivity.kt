package com.example.a126lttd02_act88_2415053122347

import android.os.Bundle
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
}