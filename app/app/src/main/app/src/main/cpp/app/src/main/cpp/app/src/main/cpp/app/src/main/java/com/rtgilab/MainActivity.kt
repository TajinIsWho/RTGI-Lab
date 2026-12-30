package com.rtgilab

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.widget.LinearLayout
import android.graphics.Color
import android.view.Gravity

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.rgb(15, 15, 20))

        val title = TextView(this)
        title.text = "RTGI LAB"
        title.textSize = 30f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "Vulkan RTGI Engine"
        status.textSize = 16f
        status.setTextColor(Color.GREEN)
        status.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(status)

        setContentView(layout)
    }
}
