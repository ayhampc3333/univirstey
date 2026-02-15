package com.example.mshroa

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.KeyEvent
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.testandtgreb.R
import kotlinx.android.synthetic.main.activity_main3.*


class MainActivity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)
        var m2=intent.extras
        var urlastqbal2=m2!!["mass2"].toString()
        web.settings.javaScriptEnabled = true
        var url=""
        web.webViewClient=object :WebViewClient(){
            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?, ): Boolean {
                url=request.toString()
                return false
            }
        }
        web.loadUrl("https://example.com/")
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {

        return if (keyCode==KeyEvent.KEYCODE_BACK && web.canGoBack()){
            web.goBack()
            true
        }else  super.onKeyDown(keyCode, event)
    }
}