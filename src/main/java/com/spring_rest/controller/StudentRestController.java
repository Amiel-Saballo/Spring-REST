package com.spring_rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring_rest.dto.StudentDto;
import com.spring_rest.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
//@CrossOrigin(origins = "http://127.0.0.1:3000", allowCredentials = "true")
public class StudentRestController {

    private StudentService studentService;

    public StudentRestController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentDto> createStudents(
            @Valid @RequestBody StudentDto studentDto) {
        StudentDto saved = studentService.createStudent(studentDto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<StudentDto> getStudentsById(@PathVariable Long id) {
        StudentDto studentdto = studentService.getStudentById(id);
        return ResponseEntity.ok(studentdto);
    }

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents() {
        List<StudentDto> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    @PutMapping("{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,
            @Valid @RequestBody StudentDto studentDto) {
        StudentDto newStudentDto = studentService.updateStudent(id, studentDto);
        return ResponseEntity.ok(newStudentDto);
    }

    @PatchMapping("{id}")
    public ResponseEntity<StudentDto> patchStudent(@PathVariable Long id,
            @Valid @RequestBody StudentDto studentDto) {
        StudentDto newStudentDto = studentService.patchStudent(id, studentDto);

        return ResponseEntity.ok(newStudentDto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        return ResponseEntity.ok("Student deleted successfully!");
    }

//    private List<Student> students;
//
//    @PostConstruct
//    public void initialize() {
//        students = new ArrayList<>();
//
//        students.add(new Student("Light", "Yagami"));
//        students.add(new Student("John", "Doe"));
//        students.add(new Student("Bob", "Doo"));
//    }
//
//    @GetMapping("/students")
//    public List<Student> getStudents() {
//        return students;
//    }
//
//    @GetMapping("/students/{studentId}")
//    public Student getStudent(@PathVariable int studentId) {
//
//        if (studentId >= students.size() || studentId < 0) {
//            throw new StudentNotFoundException(
//                    "Student ID: " + studentId + " not found!");
//        }
//
//        return students.get(studentId);
//    }
}
