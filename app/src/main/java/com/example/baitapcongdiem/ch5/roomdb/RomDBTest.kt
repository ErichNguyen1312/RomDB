package com.example.baitapcongdiem.ch5.roomdb

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.baitapcongdiem.R

class RomDBTest : AppCompatActivity() {
    lateinit var edtTen: EditText
    lateinit var edtGia: EditText
    lateinit var btnThem: Button
    lateinit var btnXoa: Button
    lateinit var btnSua: Button
    lateinit var btnThoat: Button
    lateinit var lvDanhSach: ListView
    lateinit var db: AppDBRoom
    lateinit var list: List<SanPhamRoom>
    var idSelected = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rom_dbtest)
        setControl()
        setEvent()


    }

    private fun setEvent() {
        db = AppDBRoom.get(this)
        loadDsSanPhamRoom()
        lvDanhSach.setOnItemClickListener { adapterView, view, i, l ->
            val sp = list[i]
            idSelected = sp.id
            edtTen.setText(sp.ten)
            edtGia.setText(sp.gia.toString())
        }

        btnThem.setOnClickListener {
            val sp = SanPhamRoom(ten = edtTen.text.toString(), gia = edtGia.text.toString().toDouble())
            db.dao().insert(sp)
            Toast.makeText(this, "Thêm thành công", Toast.LENGTH_SHORT).show()
            loadDsSanPhamRoom()
            clearInput()

        }
        btnXoa.setOnClickListener {
            if (idSelected != -1) {
                db.dao().delete(SanPhamRoom(idSelected, edtTen.text.toString(), edtGia.text.toString().toDouble()))
                Toast.makeText(this, "Xóa thành công", Toast.LENGTH_SHORT).show()
                loadDsSanPhamRoom()
                clearInput()
            }

        }
        btnSua.setOnClickListener {
            if (idSelected != -1) {
                db.dao().update(SanPhamRoom(idSelected, edtTen.text.toString(), edtGia.text.toString().toDouble()))
                Toast.makeText(this, "Sửa thành công", Toast.LENGTH_SHORT).show()
                loadDsSanPhamRoom()
                clearInput()
            }

        }
        btnThoat.setOnClickListener {
//            AlertDialog.Builder(this)
//                .setTitle("Thoát ứng dụng")
//                .setMessage("Bạn có muốn thoát ?")
//                .setPositiveButton("Có") { _, _ -> finishAffinity()}
//                .setNegativeButton("Không", null)
//                .show()

            finish()
        }
    }

    private fun setControl() {
        edtTen = findViewById(R.id.edtTen)
        edtGia = findViewById(R.id.edtGia)
        btnThem = findViewById(R.id.btnThem)
        btnXoa = findViewById(R.id.btnXoa)
        btnSua = findViewById(R.id.btnSua)
        btnThoat = findViewById(R.id.btnThoat)
        lvDanhSach = findViewById(R.id.lvDanhSach)

    }

    private fun loadDsSanPhamRoom() {
        list = db.dao().getAll()
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, list)
        lvDanhSach.adapter = adapter
        idSelected = -1
    }
    fun clearInput(){

        edtTen.setText("")
        edtGia.setText("")
        edtGia.requestFocus()
    }

}