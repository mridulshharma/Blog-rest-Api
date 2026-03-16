package com.exampleprojectparam.blog_rest_api.controller;

import com.exampleprojectparam.blog_rest_api.payload.LoginDto;
import com.exampleprojectparam.blog_rest_api.payload.RegisterDto;
import com.exampleprojectparam.blog_rest_api.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class AuthContoller {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterDto registerDto){
        String res = authService.register(registerDto);
        return ResponseEntity.ok(res);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto){
        String res = authService.login(loginDto);
        return ResponseEntity.ok(res);
    }
}
