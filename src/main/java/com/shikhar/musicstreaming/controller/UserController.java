package com.shikhar.musicstreaming.controller;


import com.shikhar.musicstreaming.entity.User;
import com.shikhar.musicstreaming.request.AuthenticationRequest;
import com.shikhar.musicstreaming.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> registeruser(@RequestBody User user) {
        log.info("Register new user");
        return ResponseEntity.ok(userService.registerUser(user));
    }


    @GetMapping("/fetch/user/{username}")
    public ResponseEntity<User> fetchUserByUSerName(@PathVariable String username) {
        log.info("Fetch user by username : {}", username);
        return ResponseEntity.ok(userService.viewUserProfileByUsername(username));
    }


    /*@PostMapping("/authenticate/user")
    public ResponseEntity loginUser(@RequestBody AuthenticationRequest request) {
        String response = userService.loginUser(request);
        if(response.equals("SUCCESS")) {
            return ResponseEntity.accepted().build();
        }
        return ResponseEntity.badRequest().build();
    }*/


}
