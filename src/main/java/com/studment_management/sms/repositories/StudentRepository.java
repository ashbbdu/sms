package com.studment_management.sms.repositories;

import com.studment_management.sms.entities.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity , Long> {
    public boolean existsByEmail (String email);
//    public boolean existsByPhone_number (String phone_number);

    public boolean existsById (Long id);
}
