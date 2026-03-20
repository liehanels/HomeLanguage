package com.example.homelanguage

import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }//code goes below here
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val swtchHomeLanguage = findViewById<Switch>(R.id.swtchHomeLanguage)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)

        btnUpdate.setOnClickListener {
            var isAfrikaans = swtchHomeLanguage.isChecked
            
            if(isAfrikaans){
                tvTitle.text = "Haai daar!"
            }
            else{
                tvTitle.text = "Hello There!"
            }
        }
    }
}