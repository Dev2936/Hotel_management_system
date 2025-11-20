package com.example.assignment1_hotel_management_system

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.Toast

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val switchNotifications = findViewById<Switch>(R.id.switchNotifications)
        val btnSaveSettings = findViewById<Button>(R.id.btnSaveSettings)
        val btnBack = findViewById<Button>(R.id.btnBack)

        btnSaveSettings.setOnClickListener {
            val notificationsEnabled = switchNotifications.isChecked
            Toast.makeText(this,
                "Settings saved!\nNotifications: ${if (notificationsEnabled) "Enabled" else "Disabled"}",
                Toast.LENGTH_LONG).show()
        }

        btnBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}