package com.shikhar.musicstreaming.service.impl;

import com.shikhar.musicstreaming.configuration.JwtUtil;
import com.shikhar.musicstreaming.entity.User;
import com.shikhar.musicstreaming.request.AuthenticationRequest;
import com.shikhar.musicstreaming.service.AuthenticateService;
import com.shikhar.musicstreaming.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class AuthenticateServiceImpl implements AuthenticateService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Override
    public String login(AuthenticationRequest request) {
        log.debug("Request : {} : {}", request.getUsername(), request.getPassword());
        authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        User user = userService.viewUserProfileByUsername(request.getUsername());

        return jwtUtil.generateToken(user.getUsername(), user.getRoles().toString());
    }
}
