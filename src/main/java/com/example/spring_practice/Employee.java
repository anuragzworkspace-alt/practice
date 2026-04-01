package com.example.spring_practice;

import jakarta.persistence.Entity;
import jakarta.transaction.Transactional;
import org.springframework.transaction.annotation.Isolation;

import java.util.Objects;
import java.util.stream.Collector;

@Entity


class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId(){
        return this.id;
    }
    public void setId(int id){
        this.id = id;
    }


//    @Override
//    public boolean equals(Object o) {
//        return this.name.equals(((Employee)o).name);
//    }
//
//    @Override
//    public int hashCode(){
//        return Integer.hashCode(id);
//
//    }
}