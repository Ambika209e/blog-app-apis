package com.bloggingApplication.blog_app_apis.services;

import com.bloggingApplication.blog_app_apis.entities.User;
import com.bloggingApplication.blog_app_apis.payloads.LoginDto;
import com.bloggingApplication.blog_app_apis.payloads.UserDto;

import java.util.List;

public interface UserService {

    UserDto createUser(UserDto user);
    UserDto updateUser(UserDto user,Integer userId);
    UserDto getUserById(Integer userId);
    List<UserDto> getAllUsers();
    void deleteUser(Integer userId);

    UserDto register(UserDto userDto);

    String verify(LoginDto user);
}
