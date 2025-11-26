package com.example.autoclick

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.content.Intent
import android.graphics.Path
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent

class AutoClickService : AccessibilityService() {
    companion object {
        const val ACTION_START = "auto_click_start"
        const val ACTION_STOP = "auto_click_stop"
    }

    private val handler = Handler(Looper.getMainLooper())
    private var running = false
    private var x = 100
    private var y = 100
    private var interval = 1000L

    private val clickRunnable = object : Runnable {
        override fun run() {
            if (!running) return
            performClick(x.toFloat(), y.toFloat())
            handler.postDelayed(this, interval)
        }
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) = Unit
    override fun onInterrupt() = Unit

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> {
                x = intent.getIntExtra("x", 100)
                y = intent.getIntExtra("y", 100)
                interval = intent.getLongExtra("interval", 1000L)
                startClicking()
            }
            ACTION_STOP -> stopClicking()
        }
        return START_STICKY
    }

    private fun startClicking() {
        if (running) return
        running = true
        handler.post(clickRunnable)
    }

    private fun stopClicking() {
        running = false
        handler.removeCallbacks(clickRunnable)
    }

    private fun performClick(px: Float, py: Float) {
        val path = Path().apply { moveTo(px, py) }
        val gesture = GestureDescription.Builder()
            .addStroke(
                GestureDescription.StrokeDescription(path, 0, 50)
            ).build()
        dispatchGesture(gesture, null, null)
    }
}
