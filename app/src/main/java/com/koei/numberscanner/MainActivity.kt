
package com.koei.numberscanner

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private lateinit var imageView: ImageView
    private lateinit var result: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 24, 24, 24)
        layout.setBackgroundColor(Color.rgb(245,248,246))

        val title = TextView(this)
        title.text = "Ko & Ei"
        title.textSize = 32f
        title.setTextColor(Color.rgb(23,107,85))
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Number Scanner"
        subtitle.textSize = 18f
        subtitle.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "ဓာတ်ပုံရွေးမယ်"

        imageView = ImageView(this)
        imageView.layoutParams = LinearLayout.LayoutParams(
            -1, 350
        )
        imageView.scaleType = ImageView.ScaleType.FIT_CENTER

        result = TextView(this)
        result.text = "စာရင်းဓာတ်ပုံကို ရွေးချယ်ပါ"
        result.textSize = 18f
        result.gravity = Gravity.CENTER

        button.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            startActivityForResult(intent, 100)
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(button)
        layout.addView(imageView)
        layout.addView(result)

        setContentView(layout)
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 &&
            resultCode == RESULT_OK &&
            data?.data != null
        ) {
            val uri: Uri = data.data!!
            imageView.setImageURI(uri)
            result.text = "ဓာတ်ပုံရွေးချယ်ပြီးပါပြီ"
        }
    }
}
