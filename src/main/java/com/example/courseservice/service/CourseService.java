
package com.example.courseservice.service;
import java.util.*;import com.example.courseservice.dto.CourseDto;
public interface CourseService{CourseDto createCourse(CourseDto d);CourseDto getCourseById(Long id);List<CourseDto> getAllCourses();CourseDto updateCourse(Long id,CourseDto d);void deleteCourse(Long id);}
