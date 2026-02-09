package com.example.jpademo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    UserRepositpory userRepositpory;

    public UserService(UserRepositpory userRepositpory) {
        this.userRepositpory = userRepositpory;
    }
    public UserClassSpringBoot createUser(UserClassSpringBoot user) {
        return userRepositpory.save(user);
    }

    public List<UserClassSpringBoot> getAllUsers() {
        return userRepositpory.findAll();
    }
}
