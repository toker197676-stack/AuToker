package com.autoker.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    private val siyah = Color.rgb(25, 25, 25)
    private val kirmizi = Color.rgb(220, 35, 50)
    private val mavi = Color.rgb(35, 100, 210)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.WHITE
        window.navigationBarColor = Color.WHITE
        window.decorView.systemUiVisibility =
            android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
            android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR

        val ana = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
            setPadding(dp(22), dp(25), dp(22), dp(20))
        }

        val logo = TextView(this).apply {
            text = "AuToker"
            textSize = 32f
            setTextColor(siyah)
            typeface = Typeface.DEFAULT_BOLD
        }

        val uzanti = TextView(this).apply {
            text = ".TR"
            textSize = 18f
            setTextColor(kirmizi)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER_VERTICAL
        }

        val logoSatiri = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            addView(logo)
            addView(uzanti)
        }

        ana.addView(logoSatiri)

        ana.addView(TextView(this).apply {
            text = "DRIVE YOUR DREAM"
            textSize = 11f
            letterSpacing = 0.2f
            setTextColor(Color.GRAY)
        })

        ana.addView(TextView(this).apply {
            text = "Hayalindeki otomobil\\nburada seni bekliyor."
            textSize = 27f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(siyah)
            setPadding(0, dp(55), 0, dp(20))
        })

        val aracKarti = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = GradientDrawable().apply {
                setColor(Color.rgb(245, 246, 249))
                cornerRadius = dp(18).toFloat()
            }
            setPadding(dp(15), dp(35), dp(15), dp(35))
        }

        aracKarti.addView(TextView(this).apply {
            text = "🏎️"
            textSize = 65f
            gravity = Gravity.CENTER
        })

        aracKarti.addView(TextView(this).apply {
            text = "Otomobil dünyasına hoş geldin"
            textSize = 17f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(siyah)
            gravity = Gravity.CENTER
        })

        ana.addView(aracKarti)

        val kesfet = TextView(this).apply {
            text = "ARAÇLARI KEŞFET"
            textSize = 15f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            background = GradientDrawable().apply {
                setColor(kirmizi)
                cornerRadius = dp(12).toFloat()
            }
            setPadding(dp(15), dp(17), dp(15), dp(17))
        }

        ana.addView(kesfet, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            topMargin = dp(25)
        })

        ana.addView(TextView(this).apply {
            text = "GÜVEN • TERCİH • ÖZGÜRLÜK"
            textSize = 11f
            gravity = Gravity.CENTER
            setTextColor(mavi)
            setPadding(0, dp(30), 0, 0)
        })

        val scroll = ScrollView(this)
        scroll.addView(ana)
        setContentView(scroll)
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}
