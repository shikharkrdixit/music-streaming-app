package com.shikhar.musicstreaming.service;

import com.shikhar.musicstreaming.entity.User;
import com.shikhar.musicstreaming.request.AuthenticationRequest;

import java.util.Optional;

public interface UserService {

    public User viewUserProfileByUsername(String username);


    public User registerUser(User user);

    public String loginUser(AuthenticationRequest request);

    public Optional<User> findUserById(Long id);

}
