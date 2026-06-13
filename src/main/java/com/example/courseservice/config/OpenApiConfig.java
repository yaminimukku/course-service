
package com.example.courseservice.config;
import org.springframework.context.annotation.*;import io.swagger.v3.oas.models.*;import io.swagger.v3.oas.models.info.Info;
@Configuration
public class OpenApiConfig{@Bean OpenAPI api(){return new OpenAPI().info(new Info().title("Course Service API").version("1.0"));}}
