package com.example.busconnect

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

class TicketsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tickets)

        val tvTicketInfo = findViewById<TextView>(R.id.tvTicketInfo)
        val tvExtraInfo = findViewById<TextView>(R.id.tvExtraInfo)
        val ivQr = findViewById<ImageView>(R.id.ivQr)

        val btnGenerateQr = findViewById<Button>(R.id.btnGenerateQr)
        val btnBuyAnother = findViewById<Button>(R.id.btnBuyAnother)

        // ===== данные =====
        val from = intent.getStringExtra("from") ?: "—"
        val to = intent.getStringExtra("to") ?: "—"
        val date = intent.getStringExtra("date") ?: "—"
        val time = intent.getStringExtra("time") ?: "—"
        val price = intent.getStringExtra("price") ?: "—"
        val seat = intent.getStringExtra("seat") ?: "—"
        val phone = intent.getStringExtra("phone") ?: "—"

        // ===== билет =====
        tvTicketInfo.text = """
            Откуда: $from
            Куда: $to
            Дата: $date
            Время: $time
            Цена: $price
        """.trimIndent()

        tvExtraInfo.text = """
            Место: $seat
            Телефон: $phone
            Статус: Оплачено
        """.trimIndent()

        // ===== QR =====
        btnGenerateQr.setOnClickListener {

            val qrData = "Билет Действителен"

            val writer = QRCodeWriter()
            val matrix = writer.encode(qrData, BarcodeFormat.QR_CODE, 500, 500)

            val bitmap = Bitmap.createBitmap(500, 500, Bitmap.Config.RGB_565)

            for (x in 0 until 500) {
                for (y in 0 until 500) {
                    bitmap.setPixel(
                        x,
                        y,
                        if (matrix[x, y]) android.graphics.Color.BLACK
                        else android.graphics.Color.WHITE
                    )
                }
            }

            ivQr.setImageBitmap(bitmap)
        }

        // ===== КУПИТЬ ЕЩЁ БИЛЕТ =====
        btnBuyAnother.setOnClickListener {
            val intent = Intent(this, ScheduleActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}