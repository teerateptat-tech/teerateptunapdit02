package com.paramet.teerateptunpadit_02

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.view.View
import android.view.animation.AlphaAnimation

class MainActivity : AppCompatActivity() {

    // ประกาศตัวแปรด้วย lateinit เพื่อกำหนดค่าทีหลัง
    private lateinit var textView: TextView
    private lateinit var myButton: Button

    // ตัวแปรสำหรับนับจำนวนครั้งที่กด
    private var clickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // เชื่อมต่อกับ View ใน layout
        textView = findViewById(R.id.textView)
        myButton = findViewById(R.id.myButton)

        // ตั้งค่า Event Listener สำหรับปุ่ม
        myButton.setOnClickListener {
            // เพิ่มจำนวนการกด
            clickCount++

            // เปลี่ยนข้อความใน TextView
            textView.text = when (clickCount) {
                1 -> "ยินดีต้อนรับ! คุณกดปุ่มแล้ว"
                2 -> "กดอีกแล้ว! ดีมาก!"
                3 -> "คุณกดปุ่มแล้ว $clickCount ครั้ง!"
                4 -> "กำลังสนุกใช่ไหม? กดแล้ว $clickCount ครั้ง!"
                5 -> "สุดยอด! $clickCount ครั้งแล้ว!"
                else -> "คุณกดปุ่มแล้วทั้งหมด $clickCount ครั้ง!"
            }

            // เปลี่ยนข้อความบนปุ่ม
            myButton.text = when (clickCount) {
                1 -> "กดอีกครั้ง!"
                2 -> "กดอีกสิ!"
                3 -> "เยี่ยมมาก!"
                4 -> "ไม่เหนื่อยเลย!"
                5 -> "สุดยอด!"
                else -> "กดต่อเลย! ($clickCount)"
            }

            // เพิ่มเอฟเฟกต์ animation
            val animation = AlphaAnimation(0.8f, 1.0f)
            animation.duration = 300
            textView.startAnimation(animation)

            // เปลี่ยนสีปุ่มเมื่อกด (เพิ่มเอฟเฟกต์)
            myButton.setBackgroundColor(
                when (clickCount % 3) {
                    0 -> resources.getColor(android.R.color.holo_blue_dark, theme)
                    1 -> resources.getColor(android.R.color.holo_green_dark, theme)
                    else -> resources.getColor(android.R.color.holo_orange_dark, theme)
                }
            )
        }

        // Event Listener แบบอื่น (ใช้ View.OnClickListener)
        myButton.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                // เรียกใช้ฟังก์ชันจัดการการคลิก
                handleButtonClick()
            }
        })

        // หรือใช้ Lambda expression แบบสั้น (แนะนำ)
        myButton.setOnClickListener { handleButtonClick() }
    }

    // ฟังก์ชันสำหรับจัดการการคลิกปุ่ม
    private fun handleButtonClick() {
        clickCount++

        // อัปเดตข้อความ
        val messages = listOf(
            "สวัสดี! กดครั้งแรก",
            "ครั้งที่สองแล้ว!",
            "สามครั้ง! ยอดเยี่ยม!",
            "คุณยังไม่หยุดเลย!",
            "พลังแห่งการกดปุ่ม!"
        )

        val messageIndex = minOf(clickCount - 1, messages.size - 1)
        textView.text = if (clickCount <= messages.size) {
            messages[messageIndex]
        } else {
            "คุณกดปุ่มแล้ว $clickCount ครั้ง!"
        }

        // เปลี่ยนสีข้อความตามจำนวนครั้งที่กด
        textView.setTextColor(
            when (clickCount % 4) {
                0 -> resources.getColor(android.R.color.holo_blue_dark, theme)
                1 -> resources.getColor(android.R.color.holo_green_dark, theme)
                2 -> resources.getColor(android.R.color.holo_red_dark, theme)
                else -> resources.getColor(android.R.color.holo_purple, theme)
            }
        )

        // อัปเดตข้อความปุ่ม
        myButton.text = "กดแล้ว ($clickCount)"
    }
}