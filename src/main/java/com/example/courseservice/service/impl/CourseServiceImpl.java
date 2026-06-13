
package com.example.courseservice.service.impl;
import java.util.*;import java.util.stream.*;
import org.springframework.stereotype.Service;
import com.example.courseservice.service.*;import com.example.courseservice.dto.*;import com.example.courseservice.entity.*;import com.example.courseservice.repository.*;import com.example.courseservice.mapper.*;import com.example.courseservice.exception.*;
@Service
public class CourseServiceImpl implements CourseService{
private final CourseRepository repo;
public CourseServiceImpl(CourseRepository repo){this.repo=repo;}
public CourseDto createCourse(CourseDto d){return CourseMapper.toDto(repo.save(CourseMapper.toEntity(d)));}
public CourseDto getCourseById(Long id){return CourseMapper.toDto(repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Course not found")));}
public List<CourseDto> getAllCourses(){return repo.findAll().stream().map(CourseMapper::toDto).collect(Collectors.toList());}
public CourseDto updateCourse(Long id,CourseDto d){Course c=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Course not found"));c.setTitle(d.getTitle());c.setDescription(d.getDescription());c.setInstructor(d.getInstructor());return CourseMapper.toDto(repo.save(c));}
public void deleteCourse(Long id){repo.delete(repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Course not found")));}
}
