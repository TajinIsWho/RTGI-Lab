package dev.openai.rtgilab

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity() {

    private external fun initializeVulkan(): Boolean

    companion object {
        init {
            System.loadLibrary("rtgi")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.gravity = Gravity.CENTER
        root.setPadding(32, 32, 32, 32)
        root.setBackgroundColor(Color.rgb(12, 14, 20))

        val title = TextView(this).apply {
            text = "RTGI LAB"
            textSize = 32f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Real-Time Global Illumination"
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val device = TextView(this).apply {
            text = "\nDEVICE: POCO X8 PRO\nRENDERER: VULKAN\nENGINE: RTGI"
            textSize = 15f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "\nENGINE STATUS: INITIALIZING"
            textSize = 16f
            setTextColor(Color.YELLOW)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(device)
        root.addView(status)

        setContentView(root)

        try {
            val initialized = initializeVulkan()
            status.text = if (initialized) {
                "\nVULKAN INITIALIZED"
            } else {
                "\nVULKAN INITIALIZATION FAILED"
            }
            status.setTextColor(
                if (initialized) Color.GREEN else Color.RED
            )
        } catch (e: UnsatisfiedLinkError) {
            status.text = "\nNATIVE ENGINE NOT FOUND"
            status.setTextColor(Color.RED)
        }
    }
}
