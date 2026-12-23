package com.example.test

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.test.data.Person

class MainActivity2 : AppCompatActivity() {
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnBack = findViewById<Button>(R.id.btnBack)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)

        val person = intent.getSerializableExtra("personData", Person::class.java) as Person

        val fullName = listOf(person.firstName, person.lastName).filter { it.isNotEmpty() }.joinToString(" ")
        val location = listOf(person.city, person.country).filter { it.isNotEmpty() }.joinToString(", ")
        tvTitle.text = getString(R.string.user_summary, fullName, location, person.age)

        btnBack.setOnClickListener {
            finish()
        }




    }
}