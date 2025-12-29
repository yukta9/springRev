package com.example.demo.controller;


import com.example.demo.DTOs.SignUpResponseDTO;
import com.example.demo.DTOs.SuccessMsgDTO;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody SignUpResponseDTO signUpResponseDTO){
        SignUpResponseDTO sign = userService.updateUSer(signUpResponseDTO);
        return ResponseEntity.ok(sign);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getuser(@PathVariable String id){
        SignUpResponseDTO sign = userService.getUser(UUID.fromString(id));
        return ResponseEntity.ok(sign);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable  String id){
        SuccessMsgDTO successMsgDTO = userService.deleteUser(UUID.fromString(id));
        return ResponseEntity.ok(successMsgDTO);
    }
}
