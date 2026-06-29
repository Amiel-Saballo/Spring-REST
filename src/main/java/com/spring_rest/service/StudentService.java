package com.spring_rest.service;

import java.util.List;

import com.spring_rest.dto.StudentDto;

public interface StudentService {

    StudentDto createStudent(StudentDto studentDto);

    StudentDto getStudentById(Long id);

    List<StudentDto> getAllStudents();

    StudentDto updateStudent(Long id, StudentDto studentDto);

    StudentDto patchStudent(Long id, StudentDto studentDto);

    void deleteStudentById(Long id);
}
