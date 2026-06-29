package com.spring_rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring_rest.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
