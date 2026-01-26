package com.icet.service;

import com.icet.dto.RoleDto;
import com.icet.dto.UserDto;

import java.util.List;

public interface UserService {
    void addUser(UserDto userDto);
    void addRole(RoleDto roleDto);
    List<UserDto> getAllUsers();
    List<RoleDto> getAllRoles();
}