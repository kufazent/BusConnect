package com.example.busconnect

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class ScheduleActivity : AppCompatActivity() {

    private lateinit var etDate: EditText
    private lateinit var btnSearch: Button
    private lateinit var spFrom: Spinner
    private lateinit var spTo: Spinner
    private lateinit var resultContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_schedule)

        // ===== INIT VIEWS =====
        spFrom = findViewById(R.id.spFrom)
        spTo = findViewById(R.id.spTo)
        etDate = findViewById(R.id.etDate)
        btnSearch = findViewById(R.id.btnSearch)
        resultContainer = findViewById(R.id.resultContainer)

        // ===== SPINNER DATA =====
        val cities = listOf("Борисоглебск", "Воронеж", "Волгоград", "Москва", "Санкт-Петербург")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            cities
        )

        spFrom.adapter = adapter
        spTo.adapter = adapter

        // ===== DATE PICKER =====
        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, year, month, day ->
                    val formattedDate =
                        String.format("%02d.%02d.%d", day, month + 1, year)
                    etDate.setText(formattedDate)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // ===== SEARCH =====
        btnSearch.setOnClickListener {

            val from = spFrom.selectedItem.toString()
            val to = spTo.selectedItem.toString()
            val date = etDate.text.toString().trim()

            if (date.isEmpty()) {
                Toast.makeText(this, "Выбери дату", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (from == to) {
                Toast.makeText(this, "Города не могут совпадать", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val trips = TripRepository.getTrips(from, to, date)
            showTrips(trips)
        }
    }

    private fun showTrips(trips: List<Trip>) {

        resultContainer.removeAllViews()

        if (trips.isEmpty()) {
            val tv = TextView(this)
            tv.text = "Рейсы не найдены"
            tv.textSize = 16f
            tv.setPadding(16, 16, 16, 16)
            resultContainer.addView(tv)
            return
        }

        for (trip in trips) {

            val view = LayoutInflater.from(this)
                .inflate(android.R.layout.simple_list_item_2, resultContainer, false)

            val title = view.findViewById<TextView>(android.R.id.text1)
            val subtitle = view.findViewById<TextView>(android.R.id.text2)

            title.text = "${trip.from} → ${trip.to}"
            subtitle.text = "${trip.date} | ${trip.time} | ${trip.price}"

            view.setPadding(24, 24, 24, 24)

            view.setOnClickListener {
                val intent = Intent(this, TripInfoActivity::class.java)
                intent.putExtra("from", trip.from)
                intent.putExtra("to", trip.to)
                intent.putExtra("date", trip.date)
                intent.putExtra("time", trip.time)
                intent.putExtra("price", trip.price)
                startActivity(intent)
            }

            resultContainer.addView(view)
        }
    }
}