package com.example.busconnect

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CheckoutActivity : AppCompatActivity() {

    private var from: String? = null
    private var to: String? = null
    private var date: String? = null
    private var time: String? = null
    private var price: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val spSeat = findViewById<Spinner>(R.id.spSeat)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etCard = findViewById<EditText>(R.id.etCard)
        val etExpiry = findViewById<EditText>(R.id.etExpiry)
        val etCvv = findViewById<EditText>(R.id.etCvv)
        val btnPay = findViewById<Button>(R.id.btnPay)
        val tvBack = findViewById<TextView>(R.id.tvBack)

        // ===== данные рейса =====
        from = intent.getStringExtra("from")
        to = intent.getStringExtra("to")
        date = intent.getStringExtra("date")
        time = intent.getStringExtra("time")
        price = intent.getStringExtra("price")

        // ===== МЕСТА (1–12) =====
        val seats = (1..12).map { "$it" }
        spSeat.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            seats
        )

        // ======================================================
        // 📌 ЖЁСТКИЕ ОГРАНИЧЕНИЯ (ВАЖНО)
        // ======================================================
        etPhone.filters = arrayOf(InputFilter.LengthFilter(11))
        etCard.filters = arrayOf(InputFilter.LengthFilter(19))
        etExpiry.filters = arrayOf(InputFilter.LengthFilter(5))
        etCvv.filters = arrayOf(InputFilter.LengthFilter(3))

        // ======================================================
        // 📱 PHONE
        // ======================================================
        etPhone.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val input = s.toString().filter { it.isDigit() }
                if (s.toString() != input) {
                    etPhone.setText(input)
                    etPhone.setSelection(input.length)
                }
            }
        })

        // ======================================================
        // 💳 CARD MASK XXXX XXXX XXXX XXXX
        // ======================================================
        etCard.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val input = s.toString().replace(" ", "").filter { it.isDigit() }
                val formatted = input.chunked(4).joinToString(" ")

                etCard.removeTextChangedListener(this)
                etCard.setText(formatted)
                etCard.setSelection(formatted.length)
                etCard.addTextChangedListener(this)
            }
        })

        // ======================================================
        // 📅 EXPIRY MM/YY
        // ======================================================
        etExpiry.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val input = s.toString().replace("/", "").filter { it.isDigit() }
                val formatted = if (input.length <= 2) input
                else input.substring(0, 2) + "/" + input.substring(2)

                etExpiry.removeTextChangedListener(this)
                etExpiry.setText(formatted)
                etExpiry.setSelection(formatted.length)
                etExpiry.addTextChangedListener(this)
            }
        })

        // ======================================================
        // 🔐 CVV
        // ======================================================
        etCvv.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val input = s.toString().filter { it.isDigit() }
                if (s.toString() != input) {
                    etCvv.setText(input)
                    etCvv.setSelection(input.length)
                }
            }
        })

        // ======================================================
        // ⬅ BACK
        // ======================================================
        tvBack.setOnClickListener {
            finish()
        }

        // ======================================================
        // 💰 PAY (С ВАЛИДАЦИЕЙ)
        // ======================================================
        btnPay.setOnClickListener {

            val seat = spSeat.selectedItem.toString()
            val phone = etPhone.text.toString().trim()
            val card = etCard.text.toString().trim()
            val expiry = etExpiry.text.toString().trim()
            val cvv = etCvv.text.toString().trim()

            if (seat.isEmpty() ||
                phone.isEmpty() ||
                card.isEmpty() ||
                expiry.isEmpty() ||
                cvv.isEmpty()
            ) {
                Toast.makeText(
                    this,
                    "Заполните все поля",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val intent = Intent(this, TicketsActivity::class.java)
            intent.putExtra("from", from)
            intent.putExtra("to", to)
            intent.putExtra("date", date)
            intent.putExtra("time", time)
            intent.putExtra("price", price)
            intent.putExtra("seat", seat)
            intent.putExtra("phone", phone)

            startActivity(intent)
            finish()
        }
    }
}