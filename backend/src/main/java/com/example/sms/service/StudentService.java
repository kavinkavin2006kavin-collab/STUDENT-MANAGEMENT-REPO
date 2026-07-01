package com.example.sms.service;

import com.example.sms.entity.Student;

import java.util.List;

/**
 * StudentService.java
 * -----------------------------------------------------
 * This is the SERVICE layer interface.
 * It defines WHAT operations are available for managing
 * students, without worrying about HOW they are done
 * (that's in StudentServiceImpl).
 *
 * The Controller talks to this interface, keeping our
 * layers nicely separated (Controller -> Service -> Repository).
 * -----------------------------------------------------
 */
public interface StudentService {

    Student addStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student updateStudent(Long id, Student updatedStudent);

    void deleteStudent(Long id);
}
