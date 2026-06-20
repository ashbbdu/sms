package com.studment_management.sms.controllers;

import com.studment_management.sms.dtos.students.AddStudentDto;
import com.studment_management.sms.dtos.students.StudentDto;
import com.studment_management.sms.services.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping(path = "/create")
    public StudentDto addStudent (@RequestBody @Valid AddStudentDto addStudentDto) {
        return studentService.addStudent(addStudentDto);
    }

    @GetMapping(path = "/list")
    public List<StudentDto> getAllStudents () {
        return studentService.getAllStudents();
    }

    @GetMapping(path = "/{studentId}")
    public StudentDto getStudentById (@PathVariable @Valid Long studentId) {
        return studentService.getStudentById(studentId);
    }

}
