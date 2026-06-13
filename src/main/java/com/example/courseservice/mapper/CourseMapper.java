
package com.example.courseservice.mapper;
import com.example.courseservice.dto.CourseDto;import com.example.courseservice.entity.Course;
public final class CourseMapper{
private CourseMapper(){}
public static CourseDto toDto(Course c){return CourseDto.builder().id(c.getId()).title(c.getTitle()).description(c.getDescription()).instructor(c.getInstructor()).build();}
public static Course toEntity(CourseDto d){return Course.builder().id(d.getId()).title(d.getTitle()).description(d.getDescription()).instructor(d.getInstructor()).build();}
}
