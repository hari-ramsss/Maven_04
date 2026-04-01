package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentGreetingController {

    private List<Student> students = new ArrayList<>();

    public StudentGreetingController() {
        // Initialize with sample students
        students.add(new Student(1, "Alice Johnson", "alice@example.com"));
        students.add(new Student(2, "Bob Smith", "bob@example.com"));
        students.add(new Student(3, "Charlie Brown", "charlie@example.com"));
    }

    /**
     * Get greeting message for all students
     */
    @GetMapping("/greet")
    public String greetAllStudents() {
        return "Welcome to the Student Greeting System!";
    }

    /**
     * Get personalized greeting for a specific student by ID
     */
    @GetMapping("/greet/{id}")
    public String greetStudent(@PathVariable int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return "Hello, " + student.getName() + "! Welcome to our system. Your email is: " + student.getEmail();
            }
        }
        return "Student with ID " + id + " not found.";
    }

    /**
     * Get greeting by student name
     */
    @GetMapping("/greet/by-name/{name}")
    public String greetByName(@PathVariable String name) {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return "Hello, " + student.getName() + "! Welcome to our learning platform!";
            }
        }
        return "Student with name '" + name + "' not found.";
    }

    /**
     * Add a new student and get greeting
     */
    @PostMapping("/greet")
    public String greetNewStudent(@RequestBody Student student) {
        students.add(student);
        return "Welcome to our system, " + student.getName() + "! Your registration is complete. Email: " + student.getEmail();
    }

    /**
     * Get all students list
     */
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    /**
     * Get detailed greeting message with student count
     */
    @GetMapping("/greet/detailed/message")
    public String getDetailedGreeting() {
        int totalStudents = students.size();
        String studentList = String.join(", ", 
            students.stream().map(Student::getName).toArray(String[]::new));
        return "Hello! We have " + totalStudents + " students in our system: " + studentList + 
               ". Together, we create an amazing learning community!";
    }
}
