package com.uteq.software.apprevistascientifica

import android.os.Bundle
import android.view.View
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.uteq.software.apprevistascientifica.utils.Enlaces

class HtmlActivity : AppCompatActivity() {
    private lateinit var web: WebView
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val url = intent.getStringExtra("url").orEmpty()
        if (!Enlaces.seguro(url)) { finish(); return }
        setContentView(R.layout.activity_html)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
            val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(i.left, i.top, i.right, i.bottom)
            w
        }
        web = findViewById(R.id.reader_web)
        val progress = findViewById<View>(R.id.reader_progress)
        val error = findViewById<View>(R.id.reader_error)
        findViewById<View>(R.id.btn_back).setOnClickListener { finish() }
        findViewById<View>(R.id.retry_reader).setOnClickListener { error.visibility = View.GONE; web.loadUrl(url) }
        web.settings.javaScriptEnabled = false
        web.settings.allowFileAccess = false
        web.settings.allowContentAccess = false
        web.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest) = !Enlaces.seguro(request.url.toString())
            override fun onPageStarted(view: WebView, url: String?, favicon: android.graphics.Bitmap?) {
                progress.visibility = View.VISIBLE
            }
            override fun onPageFinished(view: WebView, url: String?) {
                progress.visibility = View.GONE
            }
            override fun onReceivedError(view: WebView, request: WebResourceRequest, failure: WebResourceError) {
                if (request.isForMainFrame) { progress.visibility = View.GONE; error.visibility = View.VISIBLE }
            }
        }
        web.loadUrl(url)
    }
    override fun onDestroy() {
        if (::web.isInitialized) { web.stopLoading(); (web.parent as? android.view.ViewGroup)?.removeView(web); web.destroy() }
        super.onDestroy()
    }
}
