
package com.example.courseservice.dto;
import lombok.*;import jakarta.validation.constraints.NotBlank;
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class CourseDto{
private Long id; @NotBlank private String title; private String description; private String instructor;
}
