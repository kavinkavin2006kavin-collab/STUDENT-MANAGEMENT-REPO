package com.example.sms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Student.java
 * -----------------------------------------------------
 * This is the ENTITY class. An "entity" is a Java class
 * that maps directly to a table in the database.
 *
 * Thanks to Spring Data JPA, we don't need to write any
 * SQL to create the table - it is generated automatically
 * from this class when the application starts.
 *
 * Each field below becomes a COLUMN in the "students" table.
 * -----------------------------------------------------
 */
@Entity
@Table(name = "students")
public class Student {

    // ---------- Primary Key ----------
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment ID
    private Long id;

    // ---------- Fields with Validation ----------
    // @NotBlank -> field cannot be null or empty (basic validation)
    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be a valid email address")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Course is required")
    @Column(nullable = false)
    private String course;

    // ---------- Constructors ----------

    // JPA requires a no-argument constructor
    public Student() {
    }

    public Student(String name, String email, String course) {
        this.name = name;
        this.email = email;
        this.course = course;
    }

    // ---------- Getters and Setters ----------
    // Required so JPA and Jackson (JSON conversion) can
    // read and write the fields.

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
