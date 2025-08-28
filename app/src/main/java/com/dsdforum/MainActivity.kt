package com.dsdforum // এই প্যাকেজ নামটি আপনার প্রজেক্টের প্যাকেজ নামের সাথে মিলিয়ে নিন
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webView)
        webView.settings.javaScriptEnabled = true
        webView.webViewClient = WebViewClient()
        webView.loadUrl("https://dsdforum.vercel.app/")

        // এখানে নতুন OnBackPressedDispatcher যোগ করা হয়েছে
        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack() // ওয়েবসাইটে আগের পেজ থাকলে ব্যাক করবে
                } else {
                    finish() // না থাকলে অ্যাপ বন্ধ হবে
                }
            }
        }
        onBackPressedDispatcher.addCallback(this, callback)
    }
}