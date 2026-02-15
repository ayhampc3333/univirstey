package com.example.testandtgreb

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var name=ArrayList<String>()
        var img=ArrayList<Int>()
        var urlall = arrayOf("https://zajel.najah.edu/","https://www.birzeit.edu/ar","https://www.alquds.edu/ar/","https://www.iugaza.edu.ps/","https://www.aaup.edu/ar")
var videoall= arrayOf("")


        adafa.setOnClickListener {
            var x=textadafa.text.toString()
            name.add(x)
            when(x){
                "الامريكية" -> img.add(R.drawable.amrekya)
                "الاسلامية" -> img.add(R.drawable.aslame)
                "النجاح" -> img.add(R.drawable.njah)
                "بير زيت" -> img.add(R.drawable.zet)
                "القدس المفتوحة" -> img.add(R.drawable.qdss)
                else -> img.add(R.drawable.imagesss)
            }
            var myadabter=customadapter(this,name,img)
            list.adapter=myadabter
        }
        list.setOnItemClickListener { adapterView, view, i, l ->
            var n=adapterView.getItemAtPosition(i)
            var intent=Intent(this,MainActivity2::class.java)
            intent.putExtra("mass",n.toString())
            intent.putExtra("massurl",urlall[i])
            startActivity(intent)
        }

    }
}