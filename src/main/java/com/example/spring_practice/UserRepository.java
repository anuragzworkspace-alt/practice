package com.example.spring_practice;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// UserRepository.java
@Repository
public class UserRepository {
    private final List<User> store = new ArrayList<>();

    public void save(User user)         { store.add(user); }
    public List<User> findAll()         { return store; }
    public long count()                 { return store.size(); }
    public Optional<User> findByName(String name) {
        return store.stream()
                .filter(u -> u.getName().equals(name))
                .findFirst();
    }
}