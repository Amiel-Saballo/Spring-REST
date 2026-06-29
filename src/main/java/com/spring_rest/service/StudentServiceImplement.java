package com.spring_rest.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.spring_rest.dto.StudentDto;
import com.spring_rest.entity.Student;
import com.spring_rest.exception.StudentNotFoundException;
import com.spring_rest.mapper.StudentMapper;
import com.spring_rest.repository.StudentRepository;

@Service
public class StudentServiceImplement implements StudentService {

    private StudentRepository studentRepo;

    public StudentServiceImplement(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    @Override
    public StudentDto createStudent(StudentDto studentDto) {
        Student student = StudentMapper.mapToStudent(studentDto);
        Student saved = studentRepo.save(student);

        return StudentMapper.mapToStudentDto(saved);
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student ID: " + id + " not found"));
        return StudentMapper.mapToStudentDto(student);
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepo.findAll();

        return students.stream()
                .map((student) -> StudentMapper.mapToStudentDto(student))
                .collect(Collectors.toList());
    }

    @Override
    public StudentDto updateStudent(Long id, StudentDto studentDto) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student ID: " + id + " not found"));

        student.setFirstName(studentDto.getFirstName());
        student.setLastName(studentDto.getLastName());
        student.setEmail(studentDto.getEmail());

        Student saved = studentRepo.save(student);
        return StudentMapper.mapToStudentDto(saved);
    }

    @Override
    public StudentDto patchStudent(Long id, StudentDto studentDto) {
        Student student = studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student ID: " + id + " not found"));

        if (studentDto.getFirstName() != null) {
            student.setFirstName(student.getFirstName());
        }

        if (studentDto.getLastName() != null) {
            student.setLastName(studentDto.getLastName());
        }

        if (studentDto.getEmail() != null) {
            student.setEmail(studentDto.getEmail());
        }

        Student saved = studentRepo.save(student);
        return StudentMapper.mapToStudentDto(saved);
    }

    @Override
    public void deleteStudentById(Long id) {
        studentRepo.findById(id).orElseThrow(() -> new StudentNotFoundException(
                "Student ID: " + id + " not found"));

        studentRepo.deleteById(id);
    }

}
