package com.example.sms.controller;

import com.example.sms.entity.Student;
import com.example.sms.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * StudentController.java
 * -----------------------------------------------------
 * This is the CONTROLLER layer (also called the API layer).
 * It exposes REST endpoints (URLs) that the frontend can
 * call using fetch(). It does NOT contain business logic
 * itself - it simply receives HTTP requests, delegates the
 * work to the Service layer, and returns HTTP responses.
 *
 * Base URL for every endpoint here: /students
 *
 * @RestController = @Controller + @ResponseBody
 *   (automatically converts returned Java objects to JSON)
 * -----------------------------------------------------
 */
@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*") // Allows the frontend (served from a different origin/port) to call this API
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * POST /students
     * Adds a new student.
     * @Valid triggers the validation rules defined in the
     * Student entity (@NotBlank, @Email). If validation
     * fails, GlobalExceptionHandler returns a 400 error.
     */
    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {
        Student savedStudent = studentService.addStudent(student);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED); // 201 Created
    }

    /**
     * GET /students
     * Returns the list of all students.
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students); // 200 OK
    }

    /**
     * GET /students/{id}
     * Returns one student by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    /**
     * PUT /students/{id}
     * Updates an existing student's details.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                   @Valid @RequestBody Student student) {
        Student updatedStudent = studentService.updateStudent(id, student);
        return ResponseEntity.ok(updatedStudent);
    }

    /**
     * DELETE /students/{id}
     * Deletes a student by ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}
