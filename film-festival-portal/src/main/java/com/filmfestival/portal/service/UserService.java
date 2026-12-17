package com.filmfestival.portal.service;

import java.util.List;

import com.filmfestival.portal.model.User;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
}