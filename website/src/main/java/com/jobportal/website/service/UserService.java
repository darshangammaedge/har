package com.jobportal.website.service;
import java.util.List;

import com.jobportal.website.dto.UserDto;

public interface UserService {
   List<UserDto> getAllUsers();

    UserDto getUserById(Long id);

    UserDto updateUser(Long id, UserDto userDto);

    void deleteUser(Long id);

    UserDto getCurrentUser(String authHeader);
}