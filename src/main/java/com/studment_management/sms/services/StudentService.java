package com.studment_management.sms.services;

import com.studment_management.sms.dtos.students.AddStudentDto;
import com.studment_management.sms.dtos.students.StudentDto;
import com.studment_management.sms.entities.StudentEntity;
import com.studment_management.sms.exceptions.ResourceNotFoundException;
import com.studment_management.sms.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    public StudentDto addStudent(AddStudentDto addStudentDto) {

//        if(studentRepository.existsByEmail(addStudentDto.getEmail())) {
//            throw new ResourceNotFoundException("User already exist !");
//        }
//
//        if(studentRepository.existsByPhone_number(addStudentDto.getPhone_number())) {
//            throw new ResourceNotFoundException("User already exist !");
//        }

        StudentEntity student = modelMapper.map(addStudentDto , StudentEntity.class);

        StudentEntity savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent , StudentDto.class);
    }

    public List<StudentDto> getAllStudents() {
        List<StudentEntity> students = studentRepository.findAll();
        return students.stream().map(res -> modelMapper.map(res , StudentDto.class)).toList();
    }


    public StudentDto getStudentById(Long studentId) {
        StudentEntity student = studentRepository.findById(studentId).orElseThrow(()
                -> new ResourceNotFoundException("User with id : " + studentId + " not found !"));
        return modelMapper.map(student , StudentDto.class);
    }
}
