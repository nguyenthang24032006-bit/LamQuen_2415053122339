package com.example.lamlon

data class LuotNhan(
    val maLuot_2339: String,
    val hoTen_2339: String,
    val soLuong_2339: Int
)
fun String.chuanHoaTen_2339(): String {
    return this.trim().replace("\\s+".toRegex(),"")
}
object QuyTacPhieu_2339{
    fun taoMaPhieu_2339(soThuTu: Int): String{
        return "L${soThuTu}"
    }
}
data class PhienNhan(
    var daNhan_2339: Int = 0
)