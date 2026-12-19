package com.playgamer.store

import android.app.Activity
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.Gravity
import android.view.inputmethod.InputMethodManager
import android.widget.*
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable

class MainActivity : Activity() {
    private val bg = Color.rgb(10, 7, 18)
    private val purple = Color.rgb(173, 91, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 34, 22, 24)
            setBackgroundColor(bg)
        }
        val title = TextView(this).apply {
            text = "🎮  Play Gamer"
            textSize = 29f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
        root.addView(title)
        val subtitle = TextView(this).apply {
            text = "Tu espacio para descubrir y descargar APK"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 8, 0, 24)
        }
        root.addView(subtitle)

        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 18, 18, 18)
            background = rounded(Color.rgb(25, 18, 38), 20)
        }
        val heading = TextView(this).apply {
            text = "Descargar una aplicación"
            textSize = 19f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
        }
        panel.addView(heading)
        val help = TextView(this).apply {
            text = "Pega el enlace directo de un archivo .apk de un sitio en el que confíes."
            textSize = 13f
            setTextColor(Color.LTGRAY)
            setPadding(0, 8, 0, 14)
        }
        panel.addView(help)
        val urlInput = EditText(this).apply {
            hint = "https://sitio.com/aplicacion.apk"
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 14f
            singleLine = true
            inputType = android.text.InputType.TYPE_TEXT_VARIATION_URI
            setPadding(14, 12, 14, 12)
            background = rounded(Color.rgb(42, 33, 57), 12)
        }
        panel.addView(urlInput)
        val download = Button(this).apply {
            text = "Descargar APK"
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = rounded(purple, 14)
            setOnClickListener {
                val raw = urlInput.text.toString().trim()
                val uri = runCatching { Uri.parse(raw) }.getOrNull()
                if (uri == null || uri.scheme != "https" || uri.host.isNullOrBlank() || !raw.lowercase().endsWith(".apk")) {
                    Toast.makeText(this@MainActivity, "Introduce un enlace HTTPS directo que termine en .apk", Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }
                (getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager)
                    .hideSoftInputFromWindow(urlInput.windowToken, 0)
                val request = DownloadManager.Request(uri)
                    .setTitle("Descargando APK")
                    .setDescription("Play Gamer está descargando el archivo")
                    .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                    .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "PlayGamer-${System.currentTimeMillis()}.apk")
                    .setAllowedOverMetered(true)
                    .setAllowedOverRoaming(false)
                val manager = getSystemService(DOWNLOAD_SERVICE) as DownloadManager
                manager.enqueue(request)
                Toast.makeText(this@MainActivity, "Descarga iniciada. Revisa las notificaciones.", Toast.LENGTH_LONG).show()
            }
        }
        val buttonParams = LinearLayout.LayoutParams(-1, 52).apply { topMargin = 16 }
        panel.addView(download, buttonParams)
        root.addView(panel)

        val note = TextView(this).apply {
            text = "Seguridad: descarga solo desde fuentes oficiales. Android te pedirá confirmar la instalación; Play Gamer no instala APK en secreto."
            textSize = 12f
            setTextColor(Color.rgb(190, 178, 205))
            setPadding(4, 18, 4, 0)
        }
        root.addView(note)
        val spacer = Space(this)
        root.addView(spacer, LinearLayout.LayoutParams(1, 0, 1f))
        val footer = TextView(this).apply {
            text = "PLAY GAMER  •  Versión 1.0"
            gravity = Gravity.CENTER
            textSize = 11f
            setTextColor(Color.GRAY)
        }
        root.addView(footer)
        setContentView(root)
    }

    private fun rounded(color: Int, radius: Int) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = radius.toFloat()
    }
}
