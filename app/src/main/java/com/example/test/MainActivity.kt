package com.example.test

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnApply = findViewById<Button>(R.id.btnApply)

        btnApply.setOnClickListener {
            val firstName = findViewById<EditText>(R.id.etFirstName).text.toString().trim()
            val lastName = findViewById<EditText>(R.id.etLastName).text.toString().trim()
            val address = findViewById<EditText>(R.id.etAddress).text.toString().trim()
            val country = findViewById<EditText>(R.id.etCountry).text.toString().trim()

            val fullName = listOf(firstName, lastName).filter { it.isNotEmpty() }.joinToString(" ")
            val location = listOf(address, country).filter { it.isNotEmpty() }.joinToString(", ")

            val tvInformation = findViewById<TextView>(R.id.tvInformation)
            tvInformation.text = getString(R.string.user_summary, fullName, location)
        }


        val btnIncrement = findViewById<Button>(R.id.btnIncrement)
        val tvNumber = findViewById<TextView>(R.id.tvNumber)
        btnIncrement.setOnClickListener {
            val currentNumber = tvNumber.text.toString().trim().toIntOrNull() ?: 0
            val nextNumber = currentNumber + 1
            tvNumber.text = getString(R.string.counter_value,nextNumber)

        }

        val btnDecrement = findViewById<Button>(R.id.btnDecrement)
        btnDecrement.setOnClickListener {
            val currentNumber = tvNumber.text.toString().trim().toIntOrNull() ?: 0
            val nextNumber = currentNumber - 1
            tvNumber.text = getString(R.string.counter_value,nextNumber)
        }

        val  btnAddition = findViewById<Button>(R.id.btnAdd)
        val etInputNumber = findViewById<EditText>(R.id.etInputNumber)

        btnAddition.setOnClickListener {
            val currentNumber = tvNumber.text.toString().trim().toIntOrNull() ?: 0
            val inputNumber = etInputNumber.text.toString().trim().toIntOrNull() ?: 0
            val sum = currentNumber + inputNumber

            tvNumber.text = getString(R.string.counter_value,sum)
            Toast.makeText(this, "added Successfully", Toast.LENGTH_LONG).show()
        }

        val btnSubtraction  =  findViewById<Button>(R.id.btnSub)
        btnSubtraction.setOnClickListener {
            val currentNumber = tvNumber.text.toString().trim().toIntOrNull() ?: 0
            val inputNumber = etInputNumber.text.toString().trim().toIntOrNull() ?: 0
            val difference = currentNumber - inputNumber

            tvNumber.text = getString(R.string.counter_value,difference)
            Toast.makeText(this, "subtracted Successfully", Toast.LENGTH_LONG).show()
        }

    }
}