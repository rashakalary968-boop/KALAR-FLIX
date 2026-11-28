package com.kalarflix.app

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var webView: WebView

    private val studioUrl = "https://tiny-mandazi-35157b.netlify.app/"
    private val adminUrl = "https://flourishing-lollipop-23fba1.netlify.app/"
    private val telegramUrl = "http://t.me/KALAR_FLIX_bot"

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.databaseEnabled = true
            settings.allowFileAccess = true
            settings.allowContentAccess = true
            settings.mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
            settings.mediaPlaybackRequiresUserGesture = false
            webChromeClient = WebChromeClient()
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView?,
                    request: WebResourceRequest?
                ): Boolean {
                    val targetUrl = request?.url?.toString() ?: return false
                    if (targetUrl.startsWith("https://t.me/") ||
                        targetUrl.startsWith("http://t.me/") ||
                        targetUrl.startsWith("tg://")
                    ) {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(targetUrl))
                        startActivity(intent)
                        return true
                    }
                    if (targetUrl.startsWith(studioUrl) || targetUrl.startsWith(adminUrl)) {
                        view?.loadUrl(targetUrl)
                        return true
                    }
                    return false
                }
            }
        }

        setContentView(webView)
        webView.loadUrl("file:///android_asset/www/index.html")
    }

    fun openStudioInApp() {
        webView.loadUrl(studioUrl)
    }

    fun openAdminInApp() {
        webView.loadUrl(adminUrl)
    }

    fun openTelegram() {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(telegramUrl)))
    }

    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
