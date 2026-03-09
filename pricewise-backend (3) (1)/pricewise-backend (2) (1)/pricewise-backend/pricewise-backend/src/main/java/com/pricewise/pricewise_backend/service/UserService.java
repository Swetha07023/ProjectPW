package com.pricewise.pricewise_backend.service;

import com.pricewise.pricewise_backend.entity.User;

public interface UserService {
    User register(String name, String email, String password);
    User login(String email, String password);
}

