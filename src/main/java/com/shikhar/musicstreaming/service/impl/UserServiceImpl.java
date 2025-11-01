package com.shikhar.musicstreaming.service.impl;

import com.shikhar.musicstreaming.CustomException.EntityNotFound;
import com.shikhar.musicstreaming.CustomException.ValidationException;
import com.shikhar.musicstreaming.entity.User;
import com.shikhar.musicstreaming.repository.UserRepository;
import com.shikhar.musicstreaming.request.AuthenticationRequest;
import com.shikhar.musicstreaming.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.persistence.EntityExistsException;
import java.util.Optional;


@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public User viewUserProfileByUsername(String username) {
        log.info("Find user by username : {}", username);
        User user = userRepository.findByUsername(username);
        if(user == null) {
            log.error("Username not found in db");
            throw new EntityNotFound("User not found");
        }
        return user;
    }

    private User findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User registerUser(User user) {
        log.info("Register user service");
        if (findUserByUsername(user.getUsername())!=null) {
            log.error("User name already exists");
            throw new ValidationException("User name already exists");
        }
        log.info("creating new user");
        String encodedString = bCryptPasswordEncoder.encode(user.getPassword());
        user.setPassword(encodedString);
        return userRepository.save(user);
    }

    @Override
    public String loginUser(AuthenticationRequest request) {
        User authenticateUser = viewUserProfileByUsername(request.getUsername());

        if(authenticateUser!=null && authenticateUser.getPassword().equals(request.getPassword())){
            return "SUCCESS";
        }
        return "FAILED";
    }

    @Override
    public Optional<User> findUserById(Long id) {
        Optional<User> user = userRepository.findById(id);
        if(user.isEmpty()) {
            log.error("UserId not found in db");
            throw new EntityNotFound("User not found");
        }
        return user;
    }


}
