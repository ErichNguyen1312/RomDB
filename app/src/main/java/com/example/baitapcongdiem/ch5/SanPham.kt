package com.example.baitapcongdiem.ch5

data class SanPham(var id: Int = 0, var ten: String, var gia: Double)
{
    override fun toString(): String {
        val msg = "Ten: $ten - Gia: $gia"
        return msg
    }
}
