package com.shikhar.musicstreaming.service.impl;


import com.shikhar.musicstreaming.CustomException.EntityNotFound;
import com.shikhar.musicstreaming.entity.User;
import com.shikhar.musicstreaming.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import javax.persistence.EntityNotFoundException;
import java.util.Collections;
import java.util.List;


@Component
public class CustomHelperUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);

        if(user == null)
            throw new EntityNotFound("User not found");

        List<SimpleGrantedAuthority> authorityList = Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRoles().name()));

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                authorityList
        );
    }
}
