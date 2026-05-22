package com.example.busconnect

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TripInfoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trip_info)

        val tvFrom = findViewById<TextView>(R.id.tvFrom)
        val tvTo = findViewById<TextView>(R.id.tvTo)
        val tvDate = findViewById<TextView>(R.id.tvDate)
        val tvTime = findViewById<TextView>(R.id.tvTime)
        val tvPrice = findViewById<TextView>(R.id.tvPrice)

        val btnBuy = findViewById<Button>(R.id.btnBuy)
        val tvBack = findViewById<TextView>(R.id.tvBack)

        // данные
        val from = intent.getStringExtra("from")
        val to = intent.getStringExtra("to")
        val date = intent.getStringExtra("date")
        val time = intent.getStringExtra("time")
        val price = intent.getStringExtra("price")

        tvFrom.text = "Откуда: $from"
        tvTo.text = "Куда: $to"
        tvDate.text = "Дата: $date"
        tvTime.text = "Время: $time"
        tvPrice.text = "Цена: $price"

        // кнопка купить
        btnBuy.setOnClickListener {
            val intent = Intent(this, CheckoutActivity::class.java)

            intent.putExtra("from", from)
            intent.putExtra("to", to)
            intent.putExtra("date", date)
            intent.putExtra("time", time)
            intent.putExtra("price", price)

            startActivity(intent)
        }

        // назад
        tvBack.setOnClickListener {
            finish()
        }
    }
}