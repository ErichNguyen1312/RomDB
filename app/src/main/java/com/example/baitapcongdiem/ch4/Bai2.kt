package com.example.baitapcongdiem.ch4

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import com.example.baitapcongdiem.R
import com.google.android.material.navigation.NavigationView

class Bai2 : AppCompatActivity() {

    lateinit var drawer: DrawerLayout
    lateinit var navigation: NavigationView
    lateinit var toggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bai2)
        setControl()
        setEvent()

    }

    private fun setControl(){
        drawer=findViewById(R.id.drawer)
        navigation=findViewById(R.id.navigation)
    }

    private fun setEvent(){
        toggle= ActionBarDrawerToggle(this, drawer, R.string.app_name, R.string.app_name)
        drawer.addDrawerListener(toggle)
        toggle.syncState()
        supportActionBar?.setDisplayHomeAsUpEnabled(true)


        navigation.setNavigationItemSelectedListener { item ->
            when(item.itemId){
                R.id.mn_TrangChu->{
                    Toast.makeText(this, "Trang Chủ", Toast.LENGTH_SHORT).show()
                }
                R.id.mn_DanhSach->{
                    Toast.makeText(this, "Danh Sách", Toast.LENGTH_SHORT).show()
                }
                R.id.mn_GioiThieu->{
                    val intent= Intent(this, TrangGioiThieu::class.java)
                    startActivity(intent)
                    Toast.makeText(this, "Giới Thiệu", Toast.LENGTH_SHORT).show()
                }
            }
            drawer.closeDrawers()
            true
        }
    }


    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main,menu) //(id.,menu)
        return super.onCreateOptionsMenu(menu)
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (toggle.onOptionsItemSelected(item)) return true
        when(item.itemId){
            R.id.mn_Timkiem->{
                Toast.makeText(this, "Tìm kiếm", Toast.LENGTH_SHORT).show()
            }
            R.id.mn_CaiDat->{
                Toast.makeText(this, "Cài Đặt", Toast.LENGTH_SHORT).show()
            }
            R.id.mn_Thoat->{
                Toast.makeText(this, "Thoát", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
        return super.onOptionsItemSelected(item)
    }
}