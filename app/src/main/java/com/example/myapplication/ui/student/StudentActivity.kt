package com.example.myapplication.ui.student

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import com.example.myapplication.R
import com.example.myapplication.data.Student

class StudentActivity : ComponentActivity() {

    private val viewModel: StudentViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student)

        val etName = findViewById<EditText>(R.id.etName)
        val etRollNo = findViewById<EditText>(R.id.etRollNo)
        val etClass = findViewById<EditText>(R.id.etClass)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etMobile = findViewById<EditText>(R.id.etMobile)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)

        fun showMessage() {
            viewModel.messageId?.let { tvMessage.setText(it) }
        }
        showMessage()

        fun EditText.value() = text.toString().trim()

        btnSubmit.setOnClickListener {
            viewModel.register(
                Student(
                    name = etName.value(),
                    rollNo = etRollNo.value(),
                    studentClass = etClass.value(),
                    email = etEmail.value(),
                    mobile = etMobile.value()
                )
            )
            showMessage()
        }
    }
}