package com.example.dualactivity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textViewWelcome = findViewById<TextView>(R.id.textViewWelcome)

        val name = intent.extras?.getString("user_name")
        textViewWelcome.text = "Bienvenue, ${name ?: "inconnu"} !"
    }
}