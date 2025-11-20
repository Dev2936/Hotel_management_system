package com.example.assignment1_hotel_management_system

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class TaskDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_detail)

        val tvTaskTitle = findViewById<TextView>(R.id.tvTaskTitle)
        val tvTaskDescription = findViewById<TextView>(R.id.tvTaskDescription)
        val btnEditTask = findViewById<Button>(R.id.btnEditTask)
        val btnDeleteTask = findViewById<Button>(R.id.btnDeleteTask)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Set sample data
        tvTaskTitle.text = "Sample Task"
        tvTaskDescription.text = "This is a sample task description for demonstration purposes."

        btnEditTask.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java)
            startActivity(intent)
        }

        btnDeleteTask.setOnClickListener {
            Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}