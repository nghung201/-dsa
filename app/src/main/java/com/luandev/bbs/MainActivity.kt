package com.luandev.bbs

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.view.ViewGroup
import android.widget.Toast

class MainActivity : Activity() {
    private val purple = Color.rgb(179, 136, 255)
    private val bg = Color.rgb(16, 10, 28)
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(bg)
        }
        val title = TextView(this).apply {
            text = "LUAN DEV"
            textSize = 30f
            setTextColor(purple)
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "BBS Assist • v1.0"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        status = TextView(this).apply {
            text = "Trạng thái: Chưa kiểm tra dịch vụ"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 28)
        }
        val enable = makeButton("MỞ CÀI ĐẶT ACCESSIBILITY")
        enable.setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }
        val tap = makeButton("THỬ CHẠM Ở TÂM MÀN HÌNH")
        tap.setOnClickListener {
            val service = TapAccessibilityService.instance
            if (service == null) {
                Toast.makeText(this, "Hãy bật LUAN DEV trong Accessibility trước", Toast.LENGTH_LONG).show()
            } else {
                service.performConfirmedCenterTap()
                status.text = "Đã gửi một thao tác chạm đơn lẻ"
            }
        }
        val refresh = makeButton("KIỂM TRA DỊCH VỤ")
        refresh.setOnClickListener {
            status.text = if (TapAccessibilityService.instance != null)
                "Trạng thái: Đã bật Accessibility"
            else "Trạng thái: Chưa bật Accessibility"
        }
        val note = TextView(this).apply {
            text = "Bản thử nghiệm có chủ đích: chỉ chạm một lần khi bạn nhấn nút. Không tự lặp, không tự farm, không đọc bộ nhớ hoặc can thiệp game."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 0)
        }
        listOf(title, subtitle, status, enable, tap, refresh, note).forEach {
            layout.addView(it, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = 14 })
        }
        setContentView(layout)
    }

    private fun makeButton(label: String) = Button(this).apply {
        text = label
        setTextColor(Color.WHITE)
        setBackgroundColor(Color.rgb(79, 40, 130))
        isAllCaps = false
    }

}
