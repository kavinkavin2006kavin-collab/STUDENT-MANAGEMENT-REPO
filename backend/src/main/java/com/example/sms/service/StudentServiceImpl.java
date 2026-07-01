package com.example.sms.service;

import com.example.sms.entity.Student;
import com.example.sms.exception.ResourceNotFoundException;
import com.example.sms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * StudentServiceImpl.java
 * -----------------------------------------------------
 * This is the SERVICE layer implementation.
 * It contains the actual BUSINESS LOGIC for managing
 * students, and talks to the Repository layer to read/
 * write data in the database.
 *
 * @Service tells Spring: "create one instance of this
 * class and manage it for me (a Spring Bean)."
 * -----------------------------------------------------
 */
@Service
public class StudentServiceImpl implements StudentService {

    // The repository is "injected" by Spring automatically.
    // We depend on the interface, not a specific implementation -
    // this is called Dependency Injection.
    private final StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Adds (saves) a new student to the database.
     */
    @Override
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    /**
     * Returns the list of ALL students in the database.
     */
    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Finds one student by ID.
     * Throws ResourceNotFoundException if no student has that ID.
     */
    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    /**
     * Updates an existing student's details.
     * First checks the student exists, then overwrites the
     * fields with new values and saves.
     */
    @Override
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existingStudent = getStudentById(id); // throws if not found

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setCourse(updatedStudent.getCourse());

        return studentRepository.save(existingStudent);
    }

    /**
     * Deletes a student by ID.
     * First checks the student exists (so we can give a proper
     * 404 error instead of a silent no-op).
     */
    @Override
    public void deleteStudent(Long id) {
        Student existingStudent = getStudentById(id); // throws if not found
        studentRepository.delete(existingStudent);
    }
}
