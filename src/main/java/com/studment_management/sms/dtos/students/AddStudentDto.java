package com.studment_management.sms.dtos.students;

import com.studment_management.sms.anotations.StudentRoleValidation;
import com.studment_management.sms.dtos.type.Course;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AddStudentDto {
    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name cannot exceed 255 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 1, message = "Age must be greater than 0")
    @Max(value = 150, message = "Age cannot exceed 150")
    private int age;

    @NotNull(message = "Course is required")
    @StudentRoleValidation
    private String course;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must be 10 digits"
    )

    private String phone_number;
}
