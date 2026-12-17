package com.filmfestival.portal.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.filmfestival.portal.model.User;
import com.filmfestival.portal.repository.UserRepository;
import com.filmfestival.portal.service.UserService;

@Service                                                        // Tells Spring that this class contains business logic and should be managed by Spring.
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {    //Spring automatically provides the UserRepository object
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}