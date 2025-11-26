package com.example.autoclick

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var xInput: EditText
    private lateinit var yInput: EditText
    private lateinit var intervalInput: EditText
    private lateinit var startBtn: Button
    private lateinit var stopBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        xInput = findViewById(R.id.xInput)
        yInput = findViewById(R.id.yInput)
        intervalInput = findViewById(R.id.intervalInput)
        startBtn = findViewById(R.id.startBtn)
        stopBtn = findViewById(R.id.stopBtn)

        if (!Settings.canDrawOverlays(this)) {
            startActivity(
                Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
            )
        }

        startBtn.setOnClickListener {
            val x = xInput.text.toString().toIntOrNull() ?: 100
            val y = yInput.text.toString().toIntOrNull() ?: 100
            val interval = intervalInput.text.toString().toLongOrNull() ?: 1000L
            val intent = Intent(this, AutoClickService::class.java).apply {
                putExtra("x", x)
                putExtra("y", y)
                putExtra("interval", interval)
                action = AutoClickService.ACTION_START
            }
            startService(intent)
        }

        stopBtn.setOnClickListener {
            val intent = Intent(this, AutoClickService::class.java).apply {
                action = AutoClickService.ACTION_STOP
            }
            startService(intent)
        }

        startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
    }
}
