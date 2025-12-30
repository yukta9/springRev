package com.example.demo.controller;


import com.example.demo.DTOs.LoginUserDTO;
import com.example.demo.DTOs.SignUpResponseDTO;
import com.example.demo.DTOs.SignUpUserDTO;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    UserService userService;

    @PostMapping("/sign-up")
    public ResponseEntity<?> createUser(@RequestBody SignUpUserDTO sign){
        SignUpResponseDTO signUpResponseDTO = userService.createUser(sign);
        return ResponseEntity.ok(signUpResponseDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginUserDTO loginUserDTO){
        String token = userService.loginUser(loginUserDTO);
        return ResponseEntity.ok(token);
    }
}
