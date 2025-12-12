package com.example.baitapcongdiem.ch5.roomdb

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface SanPhamRoomDao {
    @Insert
    fun insert(sp: SanPhamRoom)
    @Update
    fun update(sp: SanPhamRoom)
    @Delete
    fun delete(sp: SanPhamRoom)
    @Query("SELECT * FROM sanpham_room")
    fun getAll(): MutableList<SanPhamRoom>

}