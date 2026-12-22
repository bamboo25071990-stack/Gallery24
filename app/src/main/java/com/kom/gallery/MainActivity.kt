
package com.kom.gallery

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import android.text.InputType

class MainActivity : Activity() {

    private lateinit var imageCount: EditText
    private lateinit var imageSize: EditText
    private lateinit var result: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 40, 28, 28)
            setBackgroundColor(Color.rgb(25, 20, 35))
        }

        val white = Color.WHITE
        val purple = Color.rgb(190, 150, 255)

        fun makeText(
            value: String,
            size: Float,
            color: Int
        ): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(8, 14, 8, 14)
            }
        }

        layout.addView(makeText("Gallery", 30f, purple))
        layout.addView(
            makeText("ระบบคำนวณพื้นที่จัดเก็บภาพ", 16f, white)
        )

        fun createInput(
            label: String,
            hint: String,
            unit: String
        ): EditText {

            layout.addView(makeText(label, 17f, white))

            val input = EditText(this).apply {
                this.hint = hint
                textSize = 18f
                setSingleLine(true)
                inputType = InputType.TYPE_CLASS_NUMBER
                setTextColor(Color.BLACK)
                setHintTextColor(Color.GRAY)
                setPadding(18, 14, 18, 14)
                setBackgroundColor(Color.WHITE)
            }

            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }

            row.addView(
                input,
                LinearLayout.LayoutParams(
                    0,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    1f
                )
            )

            row.addView(makeText(unit, 16f, white))
            layout.addView(row)

            return input
        }

        imageCount = createInput(
            "จำนวนภาพ",
            "กรอกจำนวนภาพ",
            "ภาพ"
        )

        imageSize = createInput(
            "ขนาดต่อภาพ",
            "กรอกขนาดต่อภาพ",
            "MB"
        )

        val calculate = Button(this).apply {
            text = "คำนวณพื้นที่"
            textSize = 17f
        }

        layout.addView(calculate)

        result = makeText(
            "พื้นที่รวมจะแสดงที่นี่",
            22f,
            purple
        )

        layout.addView(result)

        val clear = Button(this).apply {
            text = "ล้างข้อมูล"
            textSize = 17f
        }

        layout.addView(clear)

        calculate.setOnClickListener {

            result.text = "พื้นที่รวมจะแสดงที่นี่"

            val count = imageCount.text.toString()
                .trim().toIntOrNull()

            val size = imageSize.text.toString()
                .trim().toIntOrNull()

            if (count == null || size == null ||
                count !in 1..1000 || size !in 1..1000
            ) {
                AlertDialog.Builder(this)
                    .setTitle("ข้อมูลไม่ถูกต้อง")
                    .setMessage(
                        "กรุณากรอกข้อมูลทั้งสองช่องเป็นจำนวนเต็ม 1–1,000"
                    )
                    .setPositiveButton("ตกลง", null)
                    .show()

                return@setOnClickListener
            }

            val total = count.toLong() * size.toLong()

            result.text = """
                พื้นที่รวม

                $total MB

                $count × $size = $total MB
            """.trimIndent()
        }

        clear.setOnClickListener {
            imageCount.text.clear()
            imageSize.text.clear()
            result.text = "พื้นที่รวมจะแสดงที่นี่"
        }

        scroll.addView(layout)
        setContentView(scroll)
    }
}
