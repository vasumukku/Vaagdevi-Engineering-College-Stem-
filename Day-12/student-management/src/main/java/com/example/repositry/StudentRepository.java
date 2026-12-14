package com.example.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.student;

public interface  StudentRepository  extends  JpaRepository<student,Long> {
    
}
