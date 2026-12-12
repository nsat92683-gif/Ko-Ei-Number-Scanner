
package com.koei.numberscanner

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 24, 24, 24)
        layout.setBackgroundColor(Color.rgb(245, 248, 246))

        val title = TextView(this)
        title.text = "Ko & Ei"
        title.textSize = 32f
        title.setTextColor(Color.rgb(23, 107, 85))
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Number Scanner"
        subtitle.textSize = 18f
        subtitle.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "ဓာတ်ပုံရွေးမယ်"

        val result = TextView(this)
        result.text = "စာရင်းဓာတ်ပုံကို ရွေးချယ်ပါ"
        result.textSize = 18f
        result.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(button)
        layout.addView(result)

        setContentView(layout)
    }
}
