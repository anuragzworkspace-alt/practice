package com.example.spring_practice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface  JPA extends JpaRepository<Employee , Long> {


    public List<Employee> findByNameAndGreaterThan(int age);
}
