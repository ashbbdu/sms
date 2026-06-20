package com.studment_management.sms.dtos.students;

import com.studment_management.sms.dtos.type.Course;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StudentDto {

    private Long id;

    private String name;

    private String email;

    private int age;

    private Course course;

    private String phone_number;

    private LocalDateTime created_at;

    private LocalDateTime updated_at;
}