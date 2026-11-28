
package com.titan.roleplay

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val serverAddress = "5.42.217.107:8137"
    private val purple = Color.rgb(115, 61, 210)
    private val bg = Color.rgb(16, 17, 22)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 24, 28, 24)
            setBackgroundColor(bg)
        }

        val title = TextView(this).apply {
            text = "TITAN"
            textSize = 38f
            letterSpacing = .18f
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "ROLEPLAY"
            textSize = 18f
            letterSpacing = .32f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.rgb(190, 160, 255))
            gravity = Gravity.CENTER
        }
        root.addView(subtitle)

        root.addView(Space(this), LinearLayout.LayoutParams(1, 28))

        val status = TextView(this).apply {
            text = "●  MOBILE ROLEPLAY"
            textSize = 14f
            setTextColor(Color.rgb(125, 220, 155))
            gravity = Gravity.CENTER
            setPadding(0, 14, 0, 14)
        }
        root.addView(status)

        val ipCard = TextView(this).apply {
            text = "SERVER ADDRESS\n$serverAddress"
            textSize = 17f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(18, 22, 18, 22)
            setBackgroundColor(Color.rgb(35, 35, 43))
        }
        root.addView(ipCard, LinearLayout.LayoutParams(-1, -2))
        ipCard.setOnClickListener {
            val clip = android.content.ClipData.newPlainText("Server IP", serverAddress)
            (getSystemService(CLIPBOARD_SERVICE) as android.content.ClipboardManager).setPrimaryClip(clip)
            Toast.makeText(this, "IP copied", Toast.LENGTH_SHORT).show()
        }

        root.addView(Space(this), LinearLayout.LayoutParams(1, 24))

        val start = Button(this).apply {
            text = "START GAME"
            textSize = 18f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            setBackgroundTintList(android.content.res.ColorStateList.valueOf(purple))
            setPadding(16, 18, 16, 18)
        }
        root.addView(start, LinearLayout.LayoutParams(-1, -2))
        start.setOnClickListener { launchClient() }

        val note = TextView(this).apply {
            text = "Tap the server address to copy it.\nClient support for direct-connect links varies."
            textSize = 12f
            setTextColor(Color.rgb(155, 155, 165))
            gravity = Gravity.CENTER
            setPadding(0, 22, 0, 0)
        }
        root.addView(note)

        val footer = TextView(this).apply {
            text = "TITAN ROLEPLAY • ANDROID LAUNCHER"
            textSize = 11f
            letterSpacing = .08f
            setTextColor(Color.rgb(105, 105, 115))
            gravity = Gravity.CENTER
            setPadding(0, 36, 0, 0)
        }
        root.addView(footer)
        setContentView(root)
    }

    private fun launchClient() {
        val uri = Uri.parse("samp://$serverAddress")
        val intent = Intent(Intent.ACTION_VIEW, uri)
        try {
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this,
                "No compatible SA-MP client handled this link. Copy the IP and open your client manually.",
                Toast.LENGTH_LONG).show()
            val clip = android.content.ClipData.newPlainText("Server IP", serverAddress)
            (getSystemService(CLIPBOARD_SERVICE) as android.content.ClipboardManager).setPrimaryClip(clip)
        }
    }
}
