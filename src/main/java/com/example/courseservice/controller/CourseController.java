
package com.example.courseservice.controller;
import java.util.*;import org.springframework.web.bind.annotation.*;import jakarta.validation.Valid;
import com.example.courseservice.dto.*;import com.example.courseservice.service.*;
@RestController @RequestMapping("/api/courses")
public class CourseController{
private final CourseService service; public CourseController(CourseService s){this.service=s;}
@PostMapping public CourseDto create(@Valid @RequestBody CourseDto d){return service.createCourse(d);}
@GetMapping("/{id}") public CourseDto get(@PathVariable Long id){return service.getCourseById(id);}
@GetMapping public List<CourseDto> all(){return service.getAllCourses();}
@PutMapping("/{id}") public CourseDto update(@PathVariable Long id,@Valid @RequestBody CourseDto d){return service.updateCourse(id,d);}
@DeleteMapping("/{id}") public ApiResponse delete(@PathVariable Long id){service.deleteCourse(id);return new ApiResponse("Deleted");}
}
