
package com.filmfestival.portal.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.filmfestival.portal.dto.request.UserRequestDTO;
import com.filmfestival.portal.dto.response.UserResponseDTO;
import com.filmfestival.portal.service.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponseDTO createUser(@Valid @RequestBody UserRequestDTO user) {                     //@Valid tells Spring to check the DTO's validation annotations before calling the service.
        return userService.createUser(user);
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
}
