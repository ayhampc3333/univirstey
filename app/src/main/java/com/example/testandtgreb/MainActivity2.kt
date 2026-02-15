package com.example.testandtgreb

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.mshroa.MainActivity3
import kotlinx.android.synthetic.main.activity_main2.*

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        var m=intent.extras
        var nameastqbal=m!!["mass"]
        var urlastqbal=m!!["massurl"].toString()
        b1.text="  موقع $nameastqbal "
        b2.text="  فيديو $nameastqbal"
        b3.text="  صوت $nameastqbal"
        b1.setOnClickListener {
            var intent=Intent(this,MainActivity3::class.java)
            intent.putExtra("mass2",urlastqbal)
            startActivity(intent)
        }
        b2.setOnClickListener {
            var intent=Intent(this,MainActivity4::class.java)
            startActivity(intent)
        }
        b3.setOnClickListener {
            var intent=Intent(this,MainActivity5::class.java)
            startActivity(intent)
        }
        back.setOnClickListener {
            var intent=Intent(this,MainActivity::class.java)
            startActivity(intent)
        }
    }
}