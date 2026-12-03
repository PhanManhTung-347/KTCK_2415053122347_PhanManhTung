package com.example.a126lttd02_act88_2415053122347

fun String.chuanHoaTen_2347():String = trim()
private val khoangTrang = Regex("[\\s\\p{Z}]+")
fun String.vietTatTen_2347(): String =
    trim().split(khoangTrang)
        .filter { it.isNotEmpty() }
        .joinToString("") { it.first().uppercaseChar().toString() }
object QuyTacVatTu_2347 {
    fun taoMaVatTu_2347(soThuTu: Int): String = "VT$soThuTu"
    fun phanLoai_2347(soLuong: Int) : String =when (soLuong){
        in 1..3 -> "Ton it"
        in 4..6 -> "Ton vua"
        in 7..9 -> "Ton nhieu"
        else -> "Khong hop le"
    }
}