package com.example.sms.repository;

import com.example.sms.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * StudentRepository.java
 * -----------------------------------------------------
 * This is the REPOSITORY layer (data access layer).
 * It handles talking to the database.
 *
 * By extending JpaRepository<Student, Long>, we
 * automatically get many ready-made methods for free:
 *   - save(student)      -> insert or update
 *   - findAll()           -> get all students
 *   - findById(id)         -> get one student
 *   - deleteById(id)       -> delete a student
 *   - existsById(id)       -> check if a student exists
 *
 * We don't need to write any SQL or implementation code -
 * Spring Data JPA generates it automatically at runtime!
 * -----------------------------------------------------
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // You can add custom queries here later if needed, e.g.:
    // Optional<Student> findByEmail(String email);
}
