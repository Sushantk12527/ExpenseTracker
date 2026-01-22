package com.ExpenseTracker.v1.service;

import com.ExpenseTracker.v1.dto.LoginRequestDto;
import com.ExpenseTracker.v1.dto.LoginResponseDto;
import com.ExpenseTracker.v1.dto.UserRequestDto;
import com.ExpenseTracker.v1.dto.UserResponseDto;
import com.ExpenseTracker.v1.entity.User;
import com.ExpenseTracker.v1.exception.InvalidCredentialsException;
import com.ExpenseTracker.v1.repository.UserRepository;
import com.ExpenseTracker.v1.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserResponseDto registerUser(UserRequestDto userRequestDto) {

        // Check if user already exists
        if(userRepository.findByEmail(userRequestDto.getEmail()).isPresent()){
            throw new InvalidCredentialsException("User already exists with this email");
        }
        // Create new user
        User user=new User();
        user.setFirstName(userRequestDto.getFirstName());
        user.setLastName(userRequestDto.getLastName());
        user.setMobile(userRequestDto.getMobile());
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
//        user.setPassword(userRequestDto.getPassword());
        user.setEmail(userRequestDto.getEmail());

        User savedUser= userRepository.save(user);

        return new UserResponseDto(
                savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(),
                savedUser.getMobile()
        );

    }

    @Override
    public LoginResponseDto login(LoginRequestDto loginDto) {
        User user=userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(()->new InvalidCredentialsException("Invalid email or password"));

        if(!passwordEncoder.matches(loginDto.getPassword(),user.getPassword())){
            throw  new InvalidCredentialsException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getEmail());

        return new LoginResponseDto(user.getFirstName()
                , user.getLastName()
                , user.getEmail()
                , user.getMobile()
                ,token
                );
    }
}
