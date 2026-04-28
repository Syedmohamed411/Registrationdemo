package com.example.Registrationdemo.repository;

import com.example.Registrationdemo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // ✅ Find student by email (used in OTP + verification)
    Student findByEmail(String email);

    // ✅ Login (email + password)
    Student findByEmailAndPassword(String email, String password);

    // ✅ Check if email already exists (registration validation)
    boolean existsByEmail(String email);
}