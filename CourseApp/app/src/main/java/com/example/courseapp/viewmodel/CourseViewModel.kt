package com.example.courseapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.courseapp.data.Course
import com.example.courseapp.repository.CourseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class CourseViewModel(private val repository: CourseRepository) : ViewModel() {

    val courses: Flow<List<Course>> = repository.allCourses

    fun addCourse(department: String, number: String, location: String) {
        viewModelScope.launch {
            val course = Course(
                department = department,
                number = number,
                location = location
            )
            repository.insertCourse(course)
        }
    }

    fun deleteCourse(course: Course) {
        viewModelScope.launch {
            repository.deleteCourse(course)
        }
    }
}