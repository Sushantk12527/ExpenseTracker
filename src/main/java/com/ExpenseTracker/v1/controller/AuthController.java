package com.ExpenseTracker.v1.controller;

import com.ExpenseTracker.v1.dto.LoginRequestDto;
import com.ExpenseTracker.v1.dto.LoginResponseDto;
import com.ExpenseTracker.v1.dto.UserRequestDto;
import com.ExpenseTracker.v1.dto.UserResponseDto;
import com.ExpenseTracker.v1.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@RequestBody UserRequestDto requestDto){
        UserResponseDto registeredUser=userService.registerUser(requestDto);
        return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginDto) {
        return new ResponseEntity<>(userService.login(loginDto), HttpStatus.OK);
    }

    @PostMapping("/Hello")
    public String hello(){
        return "Hello World";
    }

}
