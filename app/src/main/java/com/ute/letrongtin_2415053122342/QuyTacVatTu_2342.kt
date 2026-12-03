package com.ute.letrongtin_2415053122342

fun String.chuanHoaTen_2342(): String {
    return this.trim()
}
fun String.vietTatTen_2342(): String {
    return this.trim()
        .split(Regex("\\s+"))
        .filter {it.isNotEmpty()}
        .map {it.first().uppercaseChar()}
        .joinToString("")
}

object QuyTacVatTu_2342 {
    fun taoMaVatTu_2342(soThuTu: Int): String {
        return "VT$soThuTu"
    }
    fun phanLoai_2342(soLuong: Int): String {
        return when (soLuong) {
            in 1..3 -> "Tốn ít"
            in 4..6 -> "Tốn vừa"
            in 7..9 -> "Tốn nhiều"
            else -> "Không hợp lệ"
        }
    }
}