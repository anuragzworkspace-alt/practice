package com.example.spring_practice;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.transaction.Transactional;

public class Address {
    private String state;
    private int code;
    @ManyToMany
    @JoinTable(name="student_courses",
        joinColumns= @JoinColumn(name="user_id"),
            inverseJoinColumns=@JoinColumn(name="address_id")
    )
    private User user;
    public Address(String state, int code) {
        this.state = state;
        this.code = code;

    }

    @Transactional(

    )
    public String getState() {return this.state;}
    public int getCode(){return this.code;}
    public void setState(String state) { this.state = state;}
    public void setCode(int code) { this.code = code;}
}
