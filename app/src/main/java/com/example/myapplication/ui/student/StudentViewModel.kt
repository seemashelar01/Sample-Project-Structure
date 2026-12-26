package com.example.myapplication.ui.student

import android.util.Patterns
import androidx.lifecycle.ViewModel
import com.example.myapplication.R
import com.example.myapplication.data.Student
import com.example.myapplication.data.StudentRepository

class StudentViewModel : ViewModel() {

    var messageId: Int? = null
        private set

    fun register(student: Student) {
        val fields = listOf(
            student.name, student.rollNo, student.studentClass, student.email, student.mobile
        )

        messageId = when {
            fields.any { it.isBlank() } -> R.string.error_empty
            !Patterns.EMAIL_ADDRESS.matcher(student.email).matches() -> R.string.error_email
            !student.mobile.matches(Regex("[0-9]{10}")) -> R.string.error_mobile
            !StudentRepository.add(student) -> R.string.error_duplicate
            else -> R.string.register_success
        }
    }
}