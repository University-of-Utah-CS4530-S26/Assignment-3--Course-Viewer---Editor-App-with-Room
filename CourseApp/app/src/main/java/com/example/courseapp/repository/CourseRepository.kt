package com.example.courseapp.repository

import com.example.courseapp.data.Course
import com.example.courseapp.data.CourseDao
import kotlinx.coroutines.flow.Flow

class CourseRepository(private val courseDao: CourseDao) {

    val allCourses: Flow<List<Course>> = courseDao.getAllCourses()

    suspend fun insertCourse(course: Course) {
        courseDao.insertCourse(course)
    }

    suspend fun deleteCourse(course: Course) {
        courseDao.deleteCourse(course)
    }

    suspend fun getCourseById(id: Int): Course? {
        return courseDao.getCourseById(id)
    }
}