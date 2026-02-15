package com.example.testandtgreb

import android.media.MediaPlayer
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_main3.*
import kotlinx.android.synthetic.main.activity_main5.*

class MainActivity5 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main5)
        var mediaa=MediaPlayer()
        button.setOnClickListener {
            if (button.text=="تشغيل"){
                mediaa.reset()
                mediaa.setDataSource("")
                mediaa.prepare()
                mediaa.start()
                button.text="ايقاف"
            }else{
mediaa.stop()
                button.text="تشغيل"
            }
        }
    }
}