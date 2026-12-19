package com.example.floatinghelper

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val overlayRequestCode = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val statusText = TextView(this).apply {
            text = "Floating Helper\nДозвіл на вікно поверх інших програм потрібен для запуску."
            textSize = 16f
            setPadding(48, 48, 48, 32)
        }

        val startButton = Button(this).apply {
            text = "Увімкнути плаваюче вікно"
            setOnClickListener { checkOverlayAndStart() }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 64, 32, 32)
            addView(statusText)
            addView(startButton)
        }

        setContentView(layout)
    }

    private fun checkOverlayAndStart() {
        if (Settings.canDrawOverlays(this)) {
            startService(Intent(this, FloatingService::class.java))
            finish()
        } else {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )
            startActivityForResult(intent, overlayRequestCode)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == overlayRequestCode && Settings.canDrawOverlays(this)) {
            startService(Intent(this, FloatingService::class.java))
            finish()
        }
    }
}
