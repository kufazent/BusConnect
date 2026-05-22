package com.example.busconnect

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // твой экран загрузки

        lifecycleScope.launch {
            delay(3500) // 3.5 секунды загрузка

            startActivity(
                Intent(this@MainActivity, LoginActivity::class.java)
            )

            finish()
        }
    }
}