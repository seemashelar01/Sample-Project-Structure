package com.example.myapplication

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class StudentActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student)

        val fields = listOf(
            R.id.etName,
            R.id.etRollNo,
            R.id.etClass,
            R.id.etEmail,
            R.id.etMobile
        ).map { findViewById<EditText>(it) }

        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)

        btnSubmit.setOnClickListener {
            tvMessage.text = if (fields.all { it.text.toString().isNotBlank() }) {
                "Student Registered Successfully!"
            } else {
                "Please fill all fields"
            }
        }
    }
}