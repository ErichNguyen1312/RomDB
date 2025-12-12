package com.example.baitapcongdiem.ch5.roomdb

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sanpham_room")
data class SanPhamRoom(
    @PrimaryKey(autoGenerate = true) var id:Int = 0,
    var ten: String,
    var gia: Double

)
