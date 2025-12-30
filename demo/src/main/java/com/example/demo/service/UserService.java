package com.example.demo.service;

import com.example.demo.DTOs.LoginUserDTO;
import com.example.demo.DTOs.SignUpResponseDTO;
import com.example.demo.DTOs.SignUpUserDTO;
import com.example.demo.DTOs.SuccessMsgDTO;

import java.util.UUID;

public interface UserService {
    public SignUpResponseDTO createUser(SignUpUserDTO signUpUserDTO);
    public SignUpResponseDTO getUser(UUID id);
    public SignUpResponseDTO updateUSer(SignUpResponseDTO sign);
    public SuccessMsgDTO deleteUser(UUID id);
    public String loginUser(LoginUserDTO login);
}
