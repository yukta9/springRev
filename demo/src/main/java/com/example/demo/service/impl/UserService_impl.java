package com.example.demo.service.impl;

import com.example.demo.DTOs.LoginUserDTO;
import com.example.demo.DTOs.SignUpResponseDTO;
import com.example.demo.DTOs.SignUpUserDTO;
import com.example.demo.DTOs.SuccessMsgDTO;
import com.example.demo.model.SecurityModel;
import com.example.demo.model.UserModel;
import com.example.demo.repository.UserRepo;
import com.example.demo.security.JWTUtils;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.UUID;

@Service
public class UserService_impl implements UserService {
    @Autowired
    JWTUtils jwtUtils;
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    PasswordEncoder passwordEncoder;
    private final UserRepo userRepo;
    public UserService_impl(UserRepo userRepo){
        this.userRepo = userRepo;
    }
    @Override
    public SignUpResponseDTO createUser(SignUpUserDTO signUpUserDTO) {
        UserModel userModel = new UserModel();
        userModel.setEmail(signUpUserDTO.getEmail());
        userModel.setPassword(passwordEncoder.encode(signUpUserDTO.getPassword()));
        userModel.setRole(signUpUserDTO.getRole());
        userModel.setStatus(signUpUserDTO.getStatus());
        userModel.setCreated_by(signUpUserDTO.getCreated_by());
        userModel.setCreated_at(new Timestamp(System.currentTimeMillis()));
        userModel.setUpdated_at(new Timestamp(System.currentTimeMillis()));
        userRepo.save(userModel);
        SignUpResponseDTO signUp = new SignUpResponseDTO(userModel.getId().toString(), userModel.getEmail(), userModel.getRole(), userModel.getStatus(), userModel.getCreated_at(), userModel.getUpdated_at());
        return signUp;
    }

    @Override
    public SignUpResponseDTO getUser(UUID id) {
        UserModel userModel = userRepo.findById(id).orElseThrow(() -> new RuntimeException());
        SignUpResponseDTO signUpResponseDTO = new SignUpResponseDTO(userModel.getId().toString(), userModel.getEmail(), userModel.getRole(), userModel.getStatus(), userModel.getCreated_at(), userModel.getUpdated_at());
        return signUpResponseDTO;
    }

    @Override
    public SignUpResponseDTO updateUSer(SignUpResponseDTO sign) {
        UserModel userModel = userRepo.findById(UUID.fromString(sign.getId())).orElseThrow(() -> new RuntimeException());
        userModel.setEmail(sign.getEmail());
        userModel.setRole(sign.getRole());
        userModel.setStatus(sign.getStatus());
        userModel.setUpdated_at(new Timestamp(System.currentTimeMillis()));
        userRepo.save(userModel);
        SignUpResponseDTO signUpResponseDTO = new SignUpResponseDTO(userModel.getId().toString(), userModel.getEmail(), userModel.getRole(), userModel.getStatus(), userModel.getCreated_at(), userModel.getUpdated_at());
        return signUpResponseDTO;
    }

    @Override
    public SuccessMsgDTO deleteUser(UUID id) {
        userRepo.deleteById(id);
        return new SuccessMsgDTO("Deleted successfully");
    }

    @Override
    public String loginUser(LoginUserDTO login) {
        UsernamePasswordAuthenticationToken user = new UsernamePasswordAuthenticationToken(login.getEmail() , login.getPassword());
        Authentication authentication  = authenticationManager.authenticate(user);
        SecurityModel securityModel = (SecurityModel) authentication.getPrincipal();
        if(securityModel.getUserModel() != null){
            String token = jwtUtils.buildToken(securityModel.getUserModel());
            return token;
        }
        return null;
    }
}
