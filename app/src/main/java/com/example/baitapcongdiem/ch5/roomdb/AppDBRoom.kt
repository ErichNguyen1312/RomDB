package com.example.baitapcongdiem.ch5.roomdb

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [SanPhamRoom::class], version = 1)
abstract class AppDBRoom: RoomDatabase() {
    abstract fun dao(): SanPhamRoomDao
    companion object {
        fun get(context: Context) =
            Room.databaseBuilder(context, AppDBRoom::class.java, "sproomdb.db")
                .allowMainThreadQueries()
                .build()
    }

}