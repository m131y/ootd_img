package com.my131.backend.service;

import com.my131.backend.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class jwtService {
    public String generateToken(User user) {

    }

    public String generateRefreshToken(User user) {

    }
}
