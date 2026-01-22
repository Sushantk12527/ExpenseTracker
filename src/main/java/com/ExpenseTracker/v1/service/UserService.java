package com.ExpenseTracker.v1.service;

import com.ExpenseTracker.v1.dto.LoginRequestDto;
import com.ExpenseTracker.v1.dto.LoginResponseDto;
import com.ExpenseTracker.v1.dto.UserRequestDto;
import com.ExpenseTracker.v1.dto.UserResponseDto;

public interface UserService {
    UserResponseDto registerUser(UserRequestDto userRequestDto);

    LoginResponseDto login(LoginRequestDto loginDto);

}
