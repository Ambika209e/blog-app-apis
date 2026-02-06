package com.bloggingApplication.blog_app_apis.controllers;

import com.bloggingApplication.blog_app_apis.entities.User;
import com.bloggingApplication.blog_app_apis.payloads.ApiResponse;
import com.bloggingApplication.blog_app_apis.payloads.LoginDto;
import com.bloggingApplication.blog_app_apis.payloads.UserDto;
import com.bloggingApplication.blog_app_apis.services.UserService;
import com.bloggingApplication.blog_app_apis.services.impl.UserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User APIs")
public class UserController {

    @Autowired
    private UserService userService;

    // POST - Create user
    @PostMapping("/")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto){
       UserDto createdUserDto = this.userService.createUser(userDto);
       return new ResponseEntity<>(createdUserDto, HttpStatus.CREATED);
    }


    // PUT - Update user
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@Valid @RequestBody UserDto userDto, @PathVariable("userId") Integer uId){
        UserDto updatedUSer = this.userService.updateUser(userDto,uId);
        return ResponseEntity.ok(updatedUSer);
    }
    // DELETE - delete user
//    @DeleteMapping("/{userId}")
//    public ResponseEntity<?> deleteUser(@PathVariable("userId") Integer uId){
//        this.userService.deleteUser(uId);
//        return new ResponseEntity(Map.of("message","User Deleted Successfully"),HttpStatus.OK);
//    }
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable("userId") Integer uId){
        this.userService.deleteUser(uId);
        return new ResponseEntity(new ApiResponse("User Deleted Successfully",true),HttpStatus.OK);
    }
    // GET - user get
    @GetMapping("/")
    @Operation(summary = "Get all Users")
    public ResponseEntity<List<UserDto>> getAllUsers(){
      return ResponseEntity.ok(this.userService.getAllUsers());
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Get User by Id")
    public ResponseEntity<UserDto> getSingleUser(@PathVariable Integer userId){
        return ResponseEntity.ok(this.userService.getUserById(userId));
    }
    @PostMapping("/register")
    public UserDto register(@RequestBody UserDto userDto) {
        return userService.register(userDto);

    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDto user) {

        return userService.verify(user);
    }
}
