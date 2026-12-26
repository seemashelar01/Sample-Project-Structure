package com.example.myapplication.data

object StudentRepository {

    private val students = mutableListOf<Student>()

    fun add(student: Student): Boolean {
        if (students.any { it.rollNo == student.rollNo && it.studentClass == student.studentClass }) {
            return false
        }
        students.add(student)
        return true
    }
}