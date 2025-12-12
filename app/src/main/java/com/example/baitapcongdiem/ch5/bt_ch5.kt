package com.example.baitapcongdiem.ch5

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.baitapcongdiem.R

class bt_ch5 : AppCompatActivity() {
    lateinit var edtTen: EditText
    lateinit var edtGia: EditText
    lateinit var btnThem: Button
    lateinit var btnXoa: Button
    lateinit var btnSua: Button
    lateinit var btnThoat: Button
    lateinit var lvDanhSach: ListView
    lateinit var db: DBSanPham
    lateinit var list: MutableList<SanPham>
    var idSelected = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bt_ch5)
        setControl()
        setEvent()

    }

    private fun setEvent() {
        db = DBSanPham(this)
        loadDSSanPham()
        lvDanhSach.setOnItemClickListener { adapterView, view, i, l ->
            val sanPham = list.get(i)
            idSelected = sanPham.id
            edtTen.setText(sanPham.ten)
            edtGia.setText(sanPham.gia.toString())
        }

        btnThem.setOnClickListener {
            val sp = SanPham(ten = edtTen.text.toString(), gia = edtGia.text.toString().toDouble())
            db.ThemSp(sp)
            Toast.makeText(this, "Đã thêm thành công", Toast.LENGTH_SHORT).show()
            loadDSSanPham()
            clearInput()
        }
        btnXoa.setOnClickListener {
            if (idSelected != -1) {
                db.XoaSp(idSelected)
                Toast.makeText(this, "Xoa thanh cong $idSelected", Toast.LENGTH_SHORT).show()
                loadDSSanPham()
                clearInput()
            }

        }
        btnSua.setOnClickListener {
            if (idSelected != -1) {
                db.SuaSp(
                    SanPham(idSelected, edtTen.text.toString(), edtGia.text.toString().toDouble())
                )
                loadDSSanPham()
                clearInput()
            }

        }
        btnThoat.setOnClickListener {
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

    fun loadDSSanPham() {
        list = db.LayDS()
        val adapter = ArrayAdapter(this,android.R.layout.simple_list_item_1, list)
        lvDanhSach.adapter = adapter

    }

    fun clearInput(){

        edtTen.setText("")
        edtGia.setText("")
        edtGia.requestFocus()
    }


}