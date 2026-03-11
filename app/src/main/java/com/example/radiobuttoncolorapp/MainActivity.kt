package com.example.radiobuttoncolorapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.graphics.Color
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val layout = findViewById<LinearLayout>(R.id.mainLayout)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)

        radioGroup.setOnCheckedChangeListener { _, checkedId ->

            val selectedRadio = findViewById<RadioButton>(checkedId)

            when (selectedRadio.id) {

                R.id.radioRed -> layout.setBackgroundColor(Color.RED)

                R.id.radioGreen -> layout.setBackgroundColor(Color.GREEN)

                R.id.radioBlue -> layout.setBackgroundColor(Color.BLUE)

            }
        }
    }
}