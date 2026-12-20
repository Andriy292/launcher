package com.neverlauncher

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/**
 * Landscape game host placeholder.
 * A real Minecraft runtime/renderer must be integrated before this can launch the game.
 */
class GameActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 24, 28, 24)
            setBackgroundColor(Color.rgb(9, 9, 13))
        }
        val title = TextView(this).apply {
            text = "NEVERLAUNCHER"
            textSize = 25f
            setTextColor(Color.rgb(168, 85, 247))
            gravity = Gravity.CENTER
        }
        val message = TextView(this).apply {
            text = "Игровой экран (Landscape)\n\nMinecraft Java Runtime ещё не интегрирован.\nЭто тест ориентации экрана, а не запущенная игра.\n\nВерсия: ${intent.getStringExtra("version") ?: "не выбрана"}"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 20)
        }
        val back = Button(this).apply {
            text = "Вернуться в лаунчер"
            setOnClickListener { finish() }
        }
        root.addView(title)
        root.addView(message)
        root.addView(back)
        setContentView(root)
    }
}
