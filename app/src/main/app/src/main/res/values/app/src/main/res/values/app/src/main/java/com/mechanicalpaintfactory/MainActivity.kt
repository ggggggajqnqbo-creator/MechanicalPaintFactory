package com.mechanicalpaintfactory

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#F5F7FA"))
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(48, 48, 48, 48)
        }

        val title = TextView(this).apply {
            text = "مصنع الطلاء الميكانيكي"
            textSize = 24f
            setTextColor(Color.parseColor("#111827"))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "إدارة الفرن الديزل والحسابات ودفعات الإنتاج"
            textSize = 16f
            setTextColor(Color.parseColor("#4B5563"))
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 0)
        }

        layout.addView(title)
        layout.addView(subtitle)
        setContentView(layout)
    }
}
