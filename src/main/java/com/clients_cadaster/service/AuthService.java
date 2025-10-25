package com.clients_cadaster.service;

import com.clients_cadaster.model.dto.LoginRequest;
import com.clients_cadaster.model.dto.UserDto;
import com.clients_cadaster.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authManager;
    private final UserService userService;

    public UserDto register(LoginRequest request){
        return userService.register(request);
    }

    public String login(LoginRequest request){
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));

        return JwtUtil.generateToken(auth.getName());
    }
}
