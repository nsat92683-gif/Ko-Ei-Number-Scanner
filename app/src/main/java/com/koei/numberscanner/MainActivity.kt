
package com.koei.numberscanner

import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.rgb(245, 248, 250))
        }

        val title = TextView(this).apply {
            text = "Ko & Ei"
            textSize = 32f
            setTextColor(Color.rgb(30, 100, 80))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Number Scanner & Calculator"
            textSize = 16f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
        }

        val cameraButton = Button(this).apply {
            text = "📷 စာရင်းဓာတ်ပုံရိုက်ရန်"
            textSize = 18f
        }

        val result = TextView(this).apply {
            text = "ဓာတ်ပုံရိုက်ပြီး စာရင်းများကို ပေါင်းနိုင်ပါပြီ"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(10, 30, 10, 10)
        }

        cameraButton.setOnClickListener {
            Toast.makeText(
                this,
                "Camera စနစ်ကို နောက်အဆင့်မှာ ချိတ်ဆက်ပါမယ်",
                Toast.LENGTH_SHORT
            ).show()
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(cameraButton)
        layout.addView(result)

        setContentView(layout)
    }
}
