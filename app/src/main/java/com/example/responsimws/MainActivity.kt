package com.example.responsimws

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(true)
        toolbar.setContentInsetsRelative(0, 0)
        toolbar.setTitleTextColor(Color.WHITE)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // form wiring: read all fields
        val inputName = findViewById<EditText>(R.id.editTextName)
        val inputNpm = findViewById<EditText>(R.id.editTextNpm)
        val inputAddress = findViewById<EditText>(R.id.editTextAddress)
        val inputAge = findViewById<EditText>(R.id.editTextAge)
        val inputWhatsApp = findViewById<EditText>(R.id.editTextWhatsApp)
        val checkA = findViewById<CheckBox>(R.id.checkBoxA)
        val checkB = findViewById<CheckBox>(R.id.checkBoxB)
        val btn = findViewById<Button>(R.id.buttonSubmit)

        btn.setOnClickListener {
            val name = inputName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, getString(R.string.toast_empty_input), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val npm = inputNpm.text.toString().trim()
            val address = inputAddress.text.toString().trim()
            val age = inputAge.text.toString().trim()
            val whatsapp = inputWhatsApp.text.toString().trim()

            val intent = Intent(this, FormResultActivity::class.java).apply {
                putExtra("EXTRA_NAME", name)
                putExtra("EXTRA_NPM", npm)
                putExtra("EXTRA_ADDRESS", address)
                putExtra("EXTRA_AGE", age)
                putExtra("EXTRA_WHATSAPP", whatsapp)
                putExtra("EXTRA_A", checkA.isChecked)
                putExtra("EXTRA_B", checkB.isChecked)
            }
            startActivity(intent)
        }
    }
}