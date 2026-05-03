package com.novacart.auth.service;

import com.novacart.auth.dto.UserDto;

public interface UserService {
    UserDto getUserByUsername(String username);
}
