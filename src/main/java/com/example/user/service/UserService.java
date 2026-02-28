package com.example.user.service;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.user.controller.UserRequest;
import com.example.user.domain.User;
import com.example.user.exception.BusinessRuleViolatedException;

@Service
public class UserService {
    // 產生 demo 用的 id
    private final Random idGenerator = new Random();

    public User createUser(UserRequest req) {
        return new User(idGenerator.nextLong(), req.getName());
    }

    public User findUser(long userId) {
        return User.EMPTY; // 假裝找不到
    }

    public void updateUserName(long id, String newName) {
        throw new BusinessRuleViolatedException("違反..."); // 假裝更新過程有違反商業邏輯
    }
}
