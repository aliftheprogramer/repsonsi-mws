package com.example.responsimws

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class FormResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val nameView = findViewById<TextView>(R.id.textViewName)
        val npmView = findViewById<TextView>(R.id.textViewNpm)
        val addressView = findViewById<TextView>(R.id.textViewAddress)
        val ageView = findViewById<TextView>(R.id.textViewAge)
        val waView = findViewById<TextView>(R.id.textViewWhatsApp)
        val optsView = findViewById<TextView>(R.id.textViewOptions)
        val backBtn = findViewById<Button>(R.id.buttonBack)

        val name = intent.getStringExtra("EXTRA_NAME") ?: ""
        val npm = intent.getStringExtra("EXTRA_NPM") ?: ""
        val address = intent.getStringExtra("EXTRA_ADDRESS") ?: ""
        val age = intent.getStringExtra("EXTRA_AGE") ?: ""
        val whatsapp = intent.getStringExtra("EXTRA_WHATSAPP") ?: ""
        val a = intent.getBooleanExtra("EXTRA_A", false)
        val b = intent.getBooleanExtra("EXTRA_B", false)

        // populate views using formatted string resources to avoid concatenation
        nameView.text = getString(R.string.result_name_value, name)
        npmView.text = getString(R.string.result_npm_value, npm)
        addressView.text = getString(R.string.result_address_value, address)
        ageView.text = getString(R.string.result_age_value, age)
        waView.text = getString(R.string.result_whatsapp_value, whatsapp)

        val yes = getString(R.string.yes)
        val no = getString(R.string.no)
        val optsText = "${getString(R.string.result_options)}\n${getString(R.string.option_a)}: ${if (a) yes else no}\n${getString(R.string.option_b)}: ${if (b) yes else no}"
        optsView.text = optsText

        backBtn.setOnClickListener { finish() }
    }
}
