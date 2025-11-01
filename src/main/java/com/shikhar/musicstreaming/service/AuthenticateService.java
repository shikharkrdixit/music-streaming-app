package com.shikhar.musicstreaming.service;

import com.shikhar.musicstreaming.entity.User;
import com.shikhar.musicstreaming.request.AuthenticationRequest;

public interface AuthenticateService {
    public String login(AuthenticationRequest request);

}
