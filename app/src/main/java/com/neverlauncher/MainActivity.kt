package com.neverlauncher

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(9, 9, 13)
    private val purple = Color.rgb(168, 85, 247)
    private var selectedVersion = "1.20.1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(18), dp(22), dp(18))
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
        }
        scroll.addView(content)

        content.addView(label("NEVER", 17, Color.LTGRAY, true).apply {
            letterSpacing = 0.22f
            gravity = Gravity.CENTER
        }, matchWrap())

        content.addView(label("LAUNCHER", 34, Color.WHITE, true).apply {
            gravity = Gravity.CENTER
            letterSpacing = 0.06f
        }, matchWrap())

        content.addView(label("MINECRAFT JAVA • ANDROID", 11, purple, true).apply {
            gravity = Gravity.CENTER
            letterSpacing = 0.12f
        }, LinearLayout.LayoutParams(-1, dp(32)))

        val profile = panel()
        profile.addView(label("ПРОФИЛЬ", 11, Color.GRAY, true))
        profile.addView(label("Игрок", 21, Color.WHITE, true))
        profile.addView(label("Локальный профиль • Offline", 13, Color.LTGRAY, false))
        content.addView(profile, matchWrap(dp(18)))

        val version = panel()
        version.addView(label("ВЫБРАННАЯ ВЕРСИЯ", 11, Color.GRAY, true))
        val versionText = label(selectedVersion, 23, Color.WHITE, true)
        version.addView(versionText)
        version.addView(label("Пока демонстрационный выбор. Установка игровых файлов ещё не подключена.", 12, Color.LTGRAY, false))
        val versions = Button(this).apply {
            text = "Выбрать версию"
            setTextColor(Color.WHITE)
            setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(55, 35, 75)))
            setOnClickListener {
                val options = arrayOf("1.8.9", "1.12.2", "1.16.5", "1.20.1", "1.21.4")
                android.app.AlertDialog.Builder(this@MainActivity)
                    .setTitle("Версия Minecraft")
                    .setItems(options) { _, which ->
                        selectedVersion = options[which]
                        versionText.text = selectedVersion
                    }.show()
            }
        }
        version.addView(versions, matchWrap(dp(8)))
        content.addView(version, matchWrap(dp(14)))

        val play = Button(this).apply {
            text = "ИГРАТЬ  ▶"
            textSize = 18f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            setBackgroundTintList(android.content.res.ColorStateList.valueOf(purple))
            setOnClickListener {
                Toast.makeText(this@MainActivity,
                    "Игровой движок пока не подключён. Сейчас откроется тестовый экран.",
                    Toast.LENGTH_LONG).show()
                startActivity(Intent(this@MainActivity, GameActivity::class.java)
                    .putExtra("version", selectedVersion))
            }
        }
        content.addView(play, LinearLayout.LayoutParams(-1, dp(58)).apply {
            topMargin = dp(20); bottomMargin = dp(12)
        })

        content.addView(label("БЫСТРЫЙ ДОСТУП", 11, Color.GRAY, true).apply {
            setPadding(0, dp(12), 0, dp(8))
        }, matchWrap())

        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        listOf("Версии", "Моды", "Настройки").forEach { name ->
            val b = Button(this).apply {
                text = name
                textSize = 12f
                setTextColor(Color.WHITE)
                setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(32, 29, 40)))
                setOnClickListener {
                    Toast.makeText(this@MainActivity, "$name — добавим следующим этапом", Toast.LENGTH_SHORT).show()
                }
            }
            row.addView(b, LinearLayout.LayoutParams(0, dp(48), 1f).apply {
                marginEnd = dp(5); marginStart = dp(5)
            })
        }
        content.addView(row, matchWrap())

        content.addView(label("NEVERLAUNCHER  •  BUILD 0.1.0", 10, Color.DKGRAY, false).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(26), 0, 0)
        }, matchWrap())

        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
    }

    private fun panel() = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(14), dp(16), dp(14))
        setBackgroundColor(Color.rgb(22, 20, 29))
    }

    private fun label(text: String, size: Int, color: Int, bold: Boolean) =
        TextView(this).apply {
            this.text = text
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(3), 0, dp(3))
        }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private fun matchWrap(top: Int = 0) = LinearLayout.LayoutParams(-1, -2).apply { topMargin = top }
}
