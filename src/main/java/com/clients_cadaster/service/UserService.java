package com.clients_cadaster.service;

import com.clients_cadaster.exceptions.UserAlreadyExistsException;
import com.clients_cadaster.model.User;
import com.clients_cadaster.model.dto.UserDto;
import com.clients_cadaster.model.dto.LoginRequest;
import com.clients_cadaster.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDto register(LoginRequest request){
        userRepository.findByUsername(request.username()).ifPresent(user -> {
            throw new UserAlreadyExistsException();
        });
        var user = User.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .role("USER")
                .build();
        user = userRepository.save(user);
        return new UserDto(user.getUsername(), user.getRole());
    }
}
