package com.example.busconnect

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val register = findViewById<TextView>(R.id.tvRegister)
        val forgot = findViewById<TextView>(R.id.tvForgot)

        val prefs = getSharedPreferences("user_data", MODE_PRIVATE)

        btnLogin.setOnClickListener {

            val inputLogin = email.text.toString().trim()
            val inputPassword = password.text.toString().trim()

            val savedLogin = prefs.getString("login", "")
            val savedEmail = prefs.getString("email", "")
            val savedPassword = prefs.getString("password", "")
            val savedFullName = prefs.getString("fullname", "—")

            if (inputLogin.isEmpty() || inputPassword.isEmpty()) {
                Toast.makeText(this, "Заполни все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if ((inputLogin == savedLogin || inputLogin == savedEmail)
                && inputPassword == savedPassword
            ) {

                Toast.makeText(this, "Вход выполнен", Toast.LENGTH_SHORT).show()

                // 👉 ПЕРЕДАЁМ ФИО В СИСТЕМУ
                val intent = Intent(this, ScheduleActivity::class.java)
                intent.putExtra("fullName", savedFullName)

                startActivity(intent)
                finish()

            } else {
                Toast.makeText(this, "Неверный логин или пароль", Toast.LENGTH_SHORT).show()
            }
        }

        register.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        forgot.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }
    }
}