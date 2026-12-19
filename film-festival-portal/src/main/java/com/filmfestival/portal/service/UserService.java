package com.filmfestival.portal.service;

import java.util.List;
import com.filmfestival.portal.dto.request.UserRequestDTO;
import com.filmfestival.portal.dto.response.UserResponseDTO;

public interface UserService {

    UserResponseDTO createUser(UserRequestDTO user);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);
}
