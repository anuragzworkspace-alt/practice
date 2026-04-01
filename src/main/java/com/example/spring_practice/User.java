package com.example.spring_practice;


import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.util.List;

public class User {
    private String name;
    private int age;

    @ManyToMany(mappedBy="user", cascade=CascadeType.ALL, fetch= FetchType.LAZY)
    private List<Address> address;

    private String qualification;

//    public User(String name, int age, Address address) {
//        this.name = name;
//        this.age = age;
//        this.address= address;
//
//    }

    public String getName() {return this.name;}
    public void setName(String name) { this.name = name;}
    public int getAge() {return this.age;}
    public void setName(int age) {this.age = age;}
//    public Address getAddress() {return this.address;}
//    public void setAddress(Address address) {this.address = address;}

}
