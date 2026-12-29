package com.example.vivoy17turboboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(0xFFF4F6FA.toInt())
        }

        val title = TextView(this).apply {
            text = "Vivo Y17 Turbo Boost"
            textSize = 25f
            setTextColor(0xFF17243A.toInt())
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "Project dasar berhasil dipasang.\n\nAplikasi ini adalah kerangka awal dan belum mengubah performa, CPU, RAM, atau pengaturan sistem perangkat."
            textSize = 16f
            setTextColor(0xFF39465A.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 24)
        }

        val note = TextView(this).apply {
            text = "Versi 1.0 • Android 9 atau lebih baru"
            textSize = 13f
            setTextColor(0xFF667085.toInt())
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(description)
        root.addView(note)
        setContentView(root)
    }
}
