package com.clients_cadaster.controller;

import com.clients_cadaster.model.dto.LoginRequest;
import com.clients_cadaster.model.dto.UserDto;
import com.clients_cadaster.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public UserDto register(@RequestBody LoginRequest request) {
        return authService.register(request);
    }

    @ResponseStatus(HttpStatus.OK)
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
       return authService.login(request);
    }
}
