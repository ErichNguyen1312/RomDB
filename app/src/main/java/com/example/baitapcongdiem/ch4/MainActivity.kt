package com.example.baitapcongdiem.ch4

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.baitapcongdiem.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.mn_Timkiem -> {
                Toast.makeText(this, "Tìm kiếm", Toast.LENGTH_SHORT).show()
            }


            R.id.mn_CaiDat -> {
                Toast.makeText(this, "Cài đặt", Toast.LENGTH_SHORT).show()
            }


            R.id.mn_Thoat -> {
                Toast.makeText(this, "Thoát", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        return super.onOptionsItemSelected(item)
    }
}