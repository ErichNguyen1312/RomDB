package com.example.baitapcongdiem.ch5

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBSanPham (context: Context): SQLiteOpenHelper(context,"DBSanPham",null,1) {
    override fun onCreate(db: SQLiteDatabase?) {
        val sql = "CREATE TABLE sanpham(id INTEGER PRIMARY KEY AUTOINCREMENT, ten TEXT, gia REAL)"
        db?.execSQL(sql)

    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        TODO("Not yet implemented")
    }

    fun ThemSp(sp: SanPham){
       writableDatabase.insert("sanpham",null, ContentValues().apply {
           put("ten",sp.ten)
           put("gia",sp.gia)
       })
    }

    fun SuaSp(sp: SanPham){
        writableDatabase.update("sanpham", ContentValues().apply {
            put("ten", sp.ten)
            put("gia", sp.gia)
        }, "id=?", arrayOf(sp.id.toString()))
    }
    fun XoaSp(id: Int){
        writableDatabase.delete("sanpham", "id=?", arrayOf(id.toString()))
    }
    fun LayDS(): MutableList<SanPham>{
        val list = mutableListOf<SanPham>()
        readableDatabase.rawQuery("SELECT * FROM sanpham", null).use {
            while (it.moveToNext())
                list.add(SanPham(it.getInt(0), it.getString(1), it.getDouble(2)))
        }
        return  list


    }

}
