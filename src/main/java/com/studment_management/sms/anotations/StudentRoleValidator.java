package com.studment_management.sms.anotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Validator;

import java.util.List;

public class StudentRoleValidator implements ConstraintValidator<StudentRoleValidation , String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        List<String> courses = List.of("BCA" , "MCA" , "BTECH" , "MTECH");
        return courses.contains(s);
    }
}
