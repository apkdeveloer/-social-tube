
package com.socialtube.app

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.widget.*
import android.view.View
import android.graphics.Color

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "Social Tube"
        title.textSize = 28f
        title.setTextColor(Color.BLUE)
        title.setPadding(20, 25, 20, 25)
        layout.addView(title)

        val url = EditText(this)
        url.hint = "Paste video or website link"
        layout.addView(url)

        val button = Button(this)
        button.text = "OPEN WEBSITE"
        layout.addView(button)

        val web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.webViewClient = WebViewClient()
        web.webChromeClient = WebChromeClient()

        layout.addView(web, LinearLayout.LayoutParams(
            -1, 0, 1f
        ))

        button.setOnClickListener {
            var link = url.text.toString().trim()
            if (!link.startsWith("http")) {
                link = "https://$link"
            }
            web.loadUrl(link)
        }

        setContentView(layout)
    }
}
