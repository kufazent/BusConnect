package com.example.busconnect

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val fullName = findViewById<EditText>(R.id.etFullName)
        val login = findViewById<EditText>(R.id.etLogin)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)

        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val goLogin = findViewById<TextView>(R.id.tvGoLogin)

        val prefs = getSharedPreferences("user_data", MODE_PRIVATE)

        btnRegister.setOnClickListener {

            val f = fullName.text.toString().trim()
            val l = login.text.toString().trim()
            val e = email.text.toString().trim()
            val p = password.text.toString().trim()

            if (f.isEmpty() || l.isEmpty() || e.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Заполни все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
                Toast.makeText(this, "Введите корректную почту", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (p.length < 6) {
                Toast.makeText(this, "Пароль должен содержать минимум 6 символов!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 💾 сохраняем
            prefs.edit().apply {
                putString("fullname", f)
                putString("login", l)
                putString("email", e)
                putString("password", p)
                apply()
            }

            Toast.makeText(this, "Регистрация успешна", Toast.LENGTH_SHORT).show()

            // 👉 ВАЖНО: передаём ФИО в LoginActivity
            val intent = Intent(this, LoginActivity::class.java)
            intent.putExtra("fullName", f)
            startActivity(intent)

            finish()
        }

        goLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}