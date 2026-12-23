package com.example.test

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.test.data.Person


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
            val city = findViewById<EditText>(R.id.etCity).text.toString().trim()
            val country = findViewById<EditText>(R.id.etCountry).text.toString().trim()
            val age = findViewById<EditText>(R.id.etAge).text.toString().trim().toIntOrNull() ?: 0
            val person = Person(firstName, lastName, city, country, age)

            Intent(this, MainActivity2::class.java).also {
                it.putExtra("personData", person)
                startActivity(it)
            }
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

        val btnActivity2 = findViewById<Button>(R.id.btnActivity2)
        btnActivity2.setOnClickListener {
            Intent(this, MainActivity2::class.java).also {
                startActivity(it)
            }
        }

    }
}